-- ============================================================
-- CineScope - Script de création de la base de données
-- A lancer une seule fois pour créer la structure complète
-- ============================================================

CREATE DATABASE IF NOT EXISTS cinescope
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE cinescope;

-- ============================================================
-- Table: users
-- (renommée depuis USER, mot réservé en SQL/MariaDB)
-- ============================================================
CREATE TABLE IF NOT EXISTS users (
    id_user          INT AUTO_INCREMENT PRIMARY KEY,
    username_user    VARCHAR(50)  NOT NULL UNIQUE,
    email_user       VARCHAR(255) NOT NULL UNIQUE,
    password_user    VARCHAR(255) NOT NULL,           -- toujours un hash BCrypt
    role_user        VARCHAR(20)  NOT NULL DEFAULT 'USER',
    enabled_user     TINYINT(1)   NOT NULL DEFAULT 1, -- 0 = compte bloque par un admin
    created_at_user  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_users_role CHECK (role_user IN ('USER', 'ADMIN'))
) ENGINE = InnoDB;

-- ============================================================
-- Table: movie
-- ============================================================
CREATE TABLE IF NOT EXISTS movie (
    id_movie              INT AUTO_INCREMENT PRIMARY KEY,
    tmdb_id_movie         INT UNIQUE,                 -- identifiant TMDB, permet l'import idempotent
    title_movie           VARCHAR(255) NOT NULL,
    original_title_movie  VARCHAR(255),
    overview_movie        TEXT,
    runtime_movie         INT,
    release_date_movie    DATE,
    poster_path_movie     VARCHAR(255),
    average_rating_movie  FLOAT,
    vote_count_movie      INT
) ENGINE = InnoDB;

-- ============================================================
-- Table: genre
-- ============================================================
CREATE TABLE IF NOT EXISTS genre (
    id_genre       INT AUTO_INCREMENT PRIMARY KEY,
    tmdb_id_genre  INT UNIQUE,
    name_genre     VARCHAR(100)
) ENGINE = InnoDB;

-- ============================================================
-- Table: person
-- ============================================================
CREATE TABLE person (
    id_person            INT AUTO_INCREMENT PRIMARY KEY,
    tmdb_id_person       INT UNIQUE,
    name_person          VARCHAR(255),
    profile_path_person  VARCHAR(255)
) ENGINE = InnoDB;

-- ============================================================
-- Table: user_favorite (USER <-> MOVIE, N:N avec position)
-- ============================================================
CREATE TABLE IF NOT EXISTS user_favorite (
    id_user                  INT NOT NULL,
    id_movie                 INT NOT NULL,
    position_user_favorite   INT,
    PRIMARY KEY (id_user, id_movie),
    CONSTRAINT fk_user_favorite_user
        FOREIGN KEY (id_user) REFERENCES users (id_user) ON DELETE CASCADE,
    CONSTRAINT fk_user_favorite_movie
        FOREIGN KEY (id_movie) REFERENCES movie (id_movie) ON DELETE CASCADE
) ENGINE = InnoDB;

-- ============================================================
-- Table: user_follow (USER <-> USER, relation réflexive N:N)
-- id_USER / id_USER du MPD -> id_follower / id_followed
-- ============================================================
CREATE TABLE IF NOT EXISTS user_follow (
    id_follower  INT NOT NULL,
    id_followed  INT NOT NULL,
    PRIMARY KEY (id_follower, id_followed),
    CONSTRAINT fk_user_follow_follower
        FOREIGN KEY (id_follower) REFERENCES users (id_user) ON DELETE CASCADE,
    CONSTRAINT fk_user_follow_followed
        FOREIGN KEY (id_followed) REFERENCES users (id_user) ON DELETE CASCADE,
    CONSTRAINT chk_user_follow_no_self CHECK (id_follower <> id_followed) -- interdit de se suivre soi-meme
) ENGINE = InnoDB;

-- ============================================================
-- Table: user_watchlist (USER <-> MOVIE, N:N)
-- ============================================================
CREATE TABLE IF NOT EXISTS user_watchlist (
    id_user   INT NOT NULL,
    id_movie  INT NOT NULL,
    PRIMARY KEY (id_user, id_movie),
    CONSTRAINT fk_user_watchlist_user
        FOREIGN KEY (id_user) REFERENCES users (id_user) ON DELETE CASCADE,
    CONSTRAINT fk_user_watchlist_movie
        FOREIGN KEY (id_movie) REFERENCES movie (id_movie) ON DELETE CASCADE
) ENGINE = InnoDB;

-- ============================================================
-- Table: user_movie_watched (USER <-> MOVIE, N:N avec attributs)
-- ============================================================
CREATE TABLE IF NOT EXISTS user_movie_watched (
    id_user                          INT NOT NULL,
    id_movie                         INT NOT NULL,
    rating_user_movie_watched        FLOAT,
    review_user_movie_watched        TEXT,
    watched_date_user_movie_watched  DATE,
    PRIMARY KEY (id_user, id_movie),
    CONSTRAINT fk_user_movie_watched_user
        FOREIGN KEY (id_user) REFERENCES users (id_user) ON DELETE CASCADE,
    CONSTRAINT fk_user_movie_watched_movie
        FOREIGN KEY (id_movie) REFERENCES movie (id_movie) ON DELETE CASCADE
) ENGINE = InnoDB;

-- ============================================================
-- Table: movie_genre (MOVIE <-> GENRE, N:N)
-- ============================================================
CREATE TABLE IF NOT EXISTS movie_genre (
    id_movie  INT NOT NULL,
    id_genre  INT NOT NULL,
    PRIMARY KEY (id_movie, id_genre),
    CONSTRAINT fk_movie_genre_movie
        FOREIGN KEY (id_movie) REFERENCES movie (id_movie) ON DELETE CASCADE,
    CONSTRAINT fk_movie_genre_genre
        FOREIGN KEY (id_genre) REFERENCES genre (id_genre) ON DELETE CASCADE
) ENGINE = InnoDB;

-- ============================================================
-- Table: movie_director (MOVIE <-> PERSON, N:N)
-- ============================================================
CREATE TABLE IF NOT EXISTS movie_director (
    id_movie   INT NOT NULL,
    id_person  INT NOT NULL,
    PRIMARY KEY (id_movie, id_person),
    CONSTRAINT fk_movie_director_movie
        FOREIGN KEY (id_movie) REFERENCES movie (id_movie) ON DELETE CASCADE,
    CONSTRAINT fk_movie_director_person
        FOREIGN KEY (id_person) REFERENCES person (id_person) ON DELETE CASCADE
) ENGINE = InnoDB;

-- ============================================================
-- Table: movie_cast (MOVIE <-> PERSON, N:N)
-- ============================================================
CREATE TABLE IF NOT EXISTS movie_cast (
    id_movie   INT NOT NULL,
    id_person  INT NOT NULL,
    PRIMARY KEY (id_movie, id_person),
    CONSTRAINT fk_movie_cast_movie
        FOREIGN KEY (id_movie) REFERENCES movie (id_movie) ON DELETE CASCADE,
    CONSTRAINT fk_movie_cast_person
        FOREIGN KEY (id_person) REFERENCES person (id_person) ON DELETE CASCADE
) ENGINE = InnoDB;

-- ============================================================
-- Table: review (USER <-> MOVIE, N:N avec attributs)
-- ============================================================
CREATE TABLE IF NOT EXISTS review (
    id_review          INT AUTO_INCREMENT PRIMARY KEY,
    id_user            INT NOT NULL,
    id_movie           INT NOT NULL,
    rating_review      FLOAT NOT NULL,
    content_review     TEXT,
    created_at_review  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at_review  DATETIME,
    CONSTRAINT uk_review_user_movie UNIQUE (id_user, id_movie), -- une seule critique par utilisateur par film
    CONSTRAINT fk_review_user
        FOREIGN KEY (id_user) REFERENCES users (id_user) ON DELETE CASCADE,
    CONSTRAINT fk_review_movie
        FOREIGN KEY (id_movie) REFERENCES movie (id_movie) ON DELETE CASCADE
) ENGINE = InnoDB;

-- ============================================================
-- Table: review_like (USER <-> REVIEW, N:N)
-- ============================================================
CREATE TABLE IF NOT EXISTS review_like (
    id_user                 INT NOT NULL,
    id_review               INT NOT NULL,
    created_at_review_like  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id_user, id_review),
    CONSTRAINT fk_review_like_user
        FOREIGN KEY (id_user) REFERENCES users (id_user) ON DELETE CASCADE,
    CONSTRAINT fk_review_like_review
        FOREIGN KEY (id_review) REFERENCES review (id_review) ON DELETE CASCADE
) ENGINE = InnoDB;

-- ============================================================
-- Table: review_report (USER <-> REVIEW, N:N avec attributs)
-- ============================================================
CREATE TABLE IF NOT EXISTS review_report (
    id_user                   INT NOT NULL,
    id_review                 INT NOT NULL,
    reason_review_report      VARCHAR(255),
    created_at_review_report  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id_user, id_review),
    CONSTRAINT fk_review_report_user
        FOREIGN KEY (id_user) REFERENCES users (id_user) ON DELETE CASCADE,
    CONSTRAINT fk_review_report_review
        FOREIGN KEY (id_review) REFERENCES review (id_review) ON DELETE CASCADE
) ENGINE = InnoDB;

-- ============================================================
-- Table: activity (fil d'activite des utilisateurs)
-- ============================================================
CREATE TABLE IF NOT EXISTS activity (
    id_activity          INT AUTO_INCREMENT PRIMARY KEY,
    id_user              INT NOT NULL,
    type_activity        VARCHAR(30) NOT NULL,
    id_movie             INT NOT NULL,
    created_at_activity  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_activity_user
        FOREIGN KEY (id_user) REFERENCES users (id_user) ON DELETE CASCADE,
    CONSTRAINT fk_activity_movie
        FOREIGN KEY (id_movie) REFERENCES movie (id_movie) ON DELETE CASCADE
) ENGINE = InnoDB;

-- ============================================================
-- Table: user_list (listes personnelles de films)
-- ============================================================
CREATE TABLE IF NOT EXISTS user_list (
    id_list          INT AUTO_INCREMENT PRIMARY KEY,
    id_user          INT NOT NULL,
    name_list        VARCHAR(100) NOT NULL,
    created_at_list  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_list_user
        FOREIGN KEY (id_user) REFERENCES users (id_user) ON DELETE CASCADE
) ENGINE = InnoDB;

-- ============================================================
-- Table: user_list_movie (films dans une liste)
-- ============================================================
CREATE TABLE IF NOT EXISTS user_list_movie (
    id_list              INT NOT NULL,
    id_movie             INT NOT NULL,
    added_at_list_movie  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id_list, id_movie),
    CONSTRAINT fk_list_movie_list
        FOREIGN KEY (id_list) REFERENCES user_list (id_list) ON DELETE CASCADE,
    CONSTRAINT fk_list_movie_movie
        FOREIGN KEY (id_movie) REFERENCES movie (id_movie) ON DELETE CASCADE
) ENGINE = InnoDB;
