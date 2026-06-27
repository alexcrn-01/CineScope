// Generateur de la collection Postman CineScope (Phase 2 : Tests API)
// Usage : node generate-collection.js
// Regenere CineScope.postman_collection.json et CineScope.postman_environment.json

const fs = require("fs");
const path = require("path");
const crypto = require("crypto");

function rawBody(obj) {
    return {
        mode: "raw",
        raw: JSON.stringify(obj, null, 4),
        options: { raw: { language: "json" } },
    };
}

function bearer(tokenVar) {
    return {
        type: "bearer",
        bearer: [{ key: "token", value: `{{${tokenVar}}}`, type: "string" }],
    };
}

function request({ name, method, url, auth, body, pre, tests }) {
    const item = {
        name,
        event: [],
        request: {
            method,
            header: [],
            url,
            auth: auth || { type: "noauth" },
        },
        response: [],
    };

    if (body) {
        item.request.header.push({ key: "Content-Type", value: "application/json" });
        item.request.body = rawBody(body);
    }

    if (pre && pre.length) {
        item.event.push({ listen: "prerequest", script: { type: "text/javascript", exec: pre } });
    }
    if (tests && tests.length) {
        item.event.push({ listen: "test", script: { type: "text/javascript", exec: tests } });
    }

    return item;
}

function folder(name, items) {
    return { name, item: items };
}

// ============================================================
// Folder 1 : Authentification
// ============================================================
const authFolder = folder("1. Authentification", [
    request({
        name: "Inscription - nouvel utilisateur",
        method: "POST",
        url: "{{baseUrl}}/auth/register",
        pre: [
            "const ts = Date.now();",
            'pm.collectionVariables.set("userEmail", `testuser_${ts}@example.com`);',
            'pm.collectionVariables.set("userUsername", `testuser_${ts}`);',
            'pm.collectionVariables.set("userPassword", "TestPass123");',
        ],
        body: { usernameUser: "{{userUsername}}", emailUser: "{{userEmail}}", passwordUser: "{{userPassword}}" },
        tests: [
            'pm.test("Statut 201 Created", function () {',
            "    pm.response.to.have.status(201);",
            "});",
            "",
            'pm.test("Un token JWT est retourne", function () {',
            "    const json = pm.response.json();",
            '    pm.expect(json.token).to.be.a("string").and.not.empty;',
            '    pm.collectionVariables.set("tokenUser", json.token);',
            "});",
        ],
    }),
    request({
        name: "Inscription - deuxieme utilisateur",
        method: "POST",
        url: "{{baseUrl}}/auth/register",
        pre: [
            "const ts = Date.now() + 1;",
            'pm.collectionVariables.set("user2Email", `testuser2_${ts}@example.com`);',
            'pm.collectionVariables.set("user2Username", `testuser2_${ts}`);',
            'pm.collectionVariables.set("user2Password", "TestPass456");',
        ],
        body: { usernameUser: "{{user2Username}}", emailUser: "{{user2Email}}", passwordUser: "{{user2Password}}" },
        tests: [
            'pm.test("Statut 201 Created", function () {',
            "    pm.response.to.have.status(201);",
            "});",
            "",
            'pm.test("Un token JWT est retourne", function () {',
            "    const json = pm.response.json();",
            '    pm.expect(json.token).to.be.a("string").and.not.empty;',
            '    pm.collectionVariables.set("tokenUser2", json.token);',
            "});",
        ],
    }),
    request({
        name: "Inscription - email deja utilise",
        method: "POST",
        url: "{{baseUrl}}/auth/register",
        body: { usernameUser: "{{user2Username}}_dup", emailUser: "{{userEmail}}", passwordUser: "TestPass123" },
        tests: [
            'pm.test("Statut 409 Conflict", function () {',
            "    pm.response.to.have.status(409);",
            "});",
            "",
            'pm.test("Message indique que l\'email est deja utilise", function () {',
            '    pm.expect(pm.response.text()).to.include("deja utilise");',
            "});",
        ],
    }),
    request({
        name: "Connexion - identifiants valides",
        method: "POST",
        url: "{{baseUrl}}/auth/login",
        body: { emailUser: "{{userEmail}}", passwordUser: "{{userPassword}}" },
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("Un token JWT est retourne", function () {',
            "    const json = pm.response.json();",
            '    pm.expect(json.token).to.be.a("string").and.not.empty;',
            '    pm.collectionVariables.set("tokenUser", json.token);',
            "});",
        ],
    }),
    request({
        name: "Connexion - mot de passe incorrect",
        method: "POST",
        url: "{{baseUrl}}/auth/login",
        body: { emailUser: "{{userEmail}}", passwordUser: "MauvaisMotDePasse" },
        tests: [
            'pm.test("Statut 401 Unauthorized", function () {',
            "    pm.response.to.have.status(401);",
            "});",
            "",
            'pm.test("Message d\'erreur explicite", function () {',
            '    pm.expect(pm.response.text()).to.include("incorrect");',
            "});",
        ],
    }),
    request({
        name: "Connexion - administrateur",
        method: "POST",
        url: "{{baseUrl}}/auth/login",
        body: { emailUser: "{{adminEmail}}", passwordUser: "{{adminPassword}}" },
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("Un token JWT admin est retourne", function () {',
            "    const json = pm.response.json();",
            '    pm.expect(json.token).to.be.a("string").and.not.empty;',
            '    pm.collectionVariables.set("tokenAdmin", json.token);',
            "});",
        ],
    }),
]);

// ============================================================
// Folder 2 : Utilisateurs
// ============================================================
const usersFolder = folder("2. Utilisateurs", [
    request({
        name: "Mon profil (utilisateur 1)",
        method: "GET",
        url: "{{baseUrl}}/users/me",
        auth: bearer("tokenUser"),
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("Le profil correspond a l\'utilisateur 1", function () {',
            "    const json = pm.response.json();",
            "    pm.expect(json.idUser).to.be.a(\"number\");",
            "    pm.expect(json.usernameUser).to.eql(pm.collectionVariables.get(\"userUsername\"));",
            "    pm.expect(json.emailUser).to.eql(pm.collectionVariables.get(\"userEmail\"));",
            '    pm.expect(json.favoriteMovies).to.be.an("array");',
            '    pm.collectionVariables.set("userId", String(json.idUser));',
            "});",
        ],
    }),
    request({
        name: "Mon profil (utilisateur 2)",
        method: "GET",
        url: "{{baseUrl}}/users/me",
        auth: bearer("tokenUser2"),
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("Le profil correspond a l\'utilisateur 2", function () {',
            "    const json = pm.response.json();",
            "    pm.expect(json.usernameUser).to.eql(pm.collectionVariables.get(\"user2Username\"));",
            '    pm.collectionVariables.set("user2Id", String(json.idUser));',
            "});",
        ],
    }),
    request({
        name: "Modifier mon profil",
        method: "PUT",
        url: "{{baseUrl}}/users/me",
        auth: bearer("tokenUser"),
        body: { usernameUser: "{{userUsername}}_edit", emailUser: "{{userEmail}}" },
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("Le nom d\'utilisateur est mis a jour", function () {',
            "    const json = pm.response.json();",
            '    pm.expect(json.usernameUser).to.eql(pm.collectionVariables.get("userUsername") + "_edit");',
            "});",
        ],
    }),
    request({
        name: "Changer mon mot de passe",
        method: "PUT",
        url: "{{baseUrl}}/users/me/password",
        auth: bearer("tokenUser"),
        body: { currentPasswordUser: "{{userPassword}}", newPasswordUser: "NewPass456" },
        tests: [
            'pm.test("Statut 204 No Content", function () {',
            "    pm.response.to.have.status(204);",
            '    pm.collectionVariables.set("userPassword", "NewPass456");',
            "});",
        ],
    }),
    request({
        name: "Profil public d'un autre utilisateur",
        method: "GET",
        url: "{{baseUrl}}/users/{{user2Id}}",
        auth: bearer("tokenUser"),
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("Le profil public ne contient pas l\'email", function () {',
            "    const json = pm.response.json();",
            "    pm.expect(json.idUser).to.eql(Number(pm.collectionVariables.get(\"user2Id\")));",
            '    pm.expect(json).to.not.have.property("emailUser");',
            "});",
        ],
    }),
    request({
        name: "Statistiques d'un utilisateur",
        method: "GET",
        url: "{{baseUrl}}/users/{{userId}}/stats",
        auth: bearer("tokenUser"),
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("Les statistiques sont a zero pour un nouvel utilisateur", function () {',
            "    const json = pm.response.json();",
            "    pm.expect(json.idUser).to.eql(Number(pm.collectionVariables.get(\"userId\")));",
            "    pm.expect(json.watchedMoviesCount).to.eql(0);",
            "    pm.expect(json.totalWatchTimeMinutes).to.eql(0);",
            '    pm.expect(json.favoriteGenres).to.be.an("array").that.is.empty;',
            "});",
        ],
    }),
    request({
        name: "Suivre un utilisateur",
        method: "POST",
        url: "{{baseUrl}}/users/{{user2Id}}/follow",
        auth: bearer("tokenUser"),
        tests: [
            'pm.test("Statut 204 No Content", function () {',
            "    pm.response.to.have.status(204);",
            "});",
        ],
    }),
    request({
        name: "Fil d'activite",
        method: "GET",
        url: "{{baseUrl}}/feed",
        auth: bearer("tokenUser"),
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("Le fil retourne une page d\'activites", function () {',
            "    const json = pm.response.json();",
            '    pm.expect(json).to.have.property("content").that.is.an("array");',
            '    pm.expect(json).to.have.property("totalElements");',
            "});",
        ],
    }),
    request({
        name: "Ne plus suivre un utilisateur",
        method: "DELETE",
        url: "{{baseUrl}}/users/{{user2Id}}/follow",
        auth: bearer("tokenUser"),
        tests: [
            'pm.test("Statut 204 No Content", function () {',
            "    pm.response.to.have.status(204);",
            "});",
        ],
    }),
]);

// ============================================================
// Folder 3 : Films
// ============================================================
const moviesFolder = folder("3. Films", [
    request({
        name: "Liste des films",
        method: "GET",
        url: "{{baseUrl}}/movies?size=5",
        auth: bearer("tokenUser"),
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("La liste contient des films", function () {',
            "    const json = pm.response.json();",
            '    pm.expect(json.content).to.be.an("array").that.is.not.empty;',
            '    pm.collectionVariables.set("movieId", String(json.content[0].idMovie));',
            "    const second = json.content.length > 1 ? json.content[1].idMovie : json.content[0].idMovie;",
            '    pm.collectionVariables.set("movieId2", String(second));',
            "});",
        ],
    }),
    request({
        name: "Recherche de films par titre",
        method: "GET",
        url: "{{baseUrl}}/movies?search=a",
        auth: bearer("tokenUser"),
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("La reponse est une page de resultats", function () {',
            "    const json = pm.response.json();",
            '    pm.expect(json.content).to.be.an("array");',
            "});",
        ],
    }),
    request({
        name: "Detail d'un film",
        method: "GET",
        url: "{{baseUrl}}/movies/{{movieId}}",
        auth: bearer("tokenUser"),
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("Le detail contient genres, realisateurs et casting", function () {',
            "    const json = pm.response.json();",
            "    pm.expect(json.idMovie).to.eql(Number(pm.collectionVariables.get(\"movieId\")));",
            '    pm.expect(json.genres).to.be.an("array");',
            '    pm.expect(json.directors).to.be.an("array");',
            '    pm.expect(json.cast).to.be.an("array");',
            "    if (json.genres.length > 0) {",
            '        pm.collectionVariables.set("genreId", String(json.genres[0].idGenre));',
            "    }",
            "    if (json.releaseDateMovie) {",
            '        pm.collectionVariables.set("movieYear", json.releaseDateMovie.substring(0, 4));',
            "    }",
            "});",
        ],
    }),
    request({
        name: "Films filtres par genre",
        method: "GET",
        url: "{{baseUrl}}/movies?genreId={{genreId}}",
        auth: bearer("tokenUser"),
        pre: [
            'if (!pm.collectionVariables.get("genreId")) {',
            '    pm.collectionVariables.set("genreId", "1");',
            "}",
        ],
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("La reponse est une page de resultats", function () {',
            "    const json = pm.response.json();",
            '    pm.expect(json.content).to.be.an("array");',
            "});",
        ],
    }),
    request({
        name: "Films filtres par annee",
        method: "GET",
        url: "{{baseUrl}}/movies?year={{movieYear}}",
        auth: bearer("tokenUser"),
        pre: [
            'if (!pm.collectionVariables.get("movieYear")) {',
            '    pm.collectionVariables.set("movieYear", "2010");',
            "}",
        ],
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("La reponse est une page de resultats", function () {',
            "    const json = pm.response.json();",
            '    pm.expect(json.content).to.be.an("array");',
            "});",
        ],
    }),
    request({
        name: "Film inexistant",
        method: "GET",
        url: "{{baseUrl}}/movies/999999",
        auth: bearer("tokenUser"),
        tests: [
            'pm.test("Statut 404 Not Found", function () {',
            "    pm.response.to.have.status(404);",
            "});",
        ],
    }),
]);

// ============================================================
// Folder 4 : Watchlist
// ============================================================
const watchlistFolder = folder("4. Watchlist", [
    request({
        name: "Voir ma watchlist (avant ajout)",
        method: "GET",
        url: "{{baseUrl}}/watchlist",
        auth: bearer("tokenUser"),
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("La watchlist est une page de films", function () {',
            "    const json = pm.response.json();",
            '    pm.expect(json.content).to.be.an("array");',
            "});",
        ],
    }),
    request({
        name: "Ajouter un film a la watchlist",
        method: "POST",
        url: "{{baseUrl}}/watchlist",
        auth: bearer("tokenUser"),
        body: { idMovie: "{{movieId}}" },
        tests: [
            'pm.test("Statut 201 Created", function () {',
            "    pm.response.to.have.status(201);",
            "});",
            "",
            'pm.test("Le film ajoute correspond", function () {',
            "    const json = pm.response.json();",
            "    pm.expect(json.idMovie).to.eql(Number(pm.collectionVariables.get(\"movieId\")));",
            "});",
        ],
    }),
    request({
        name: "Verifier la presence dans la watchlist",
        method: "GET",
        url: "{{baseUrl}}/watchlist",
        auth: bearer("tokenUser"),
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("Le film figure dans la watchlist", function () {',
            "    const json = pm.response.json();",
            "    const movieId = Number(pm.collectionVariables.get(\"movieId\"));",
            "    pm.expect(json.content.some(m => m.idMovie === movieId)).to.be.true;",
            "});",
        ],
    }),
    request({
        name: "Retirer un film de la watchlist",
        method: "DELETE",
        url: "{{baseUrl}}/watchlist/{{movieId}}",
        auth: bearer("tokenUser"),
        tests: [
            'pm.test("Statut 204 No Content", function () {',
            "    pm.response.to.have.status(204);",
            "});",
        ],
    }),
    request({
        name: "Marquer un film comme vu",
        method: "POST",
        url: "{{baseUrl}}/watched",
        auth: bearer("tokenUser"),
        body: { idMovie: "{{movieId}}", watchedDateUserMovieWatched: "2026-01-15" },
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("Le film est marque comme vu a la bonne date", function () {',
            "    const json = pm.response.json();",
            "    pm.expect(json.idMovie).to.eql(Number(pm.collectionVariables.get(\"movieId\")));",
            '    pm.expect(json.watchedDateUserMovieWatched).to.eql("2026-01-15");',
            "});",
        ],
    }),
    request({
        name: "Voir mes films vus",
        method: "GET",
        url: "{{baseUrl}}/watched",
        auth: bearer("tokenUser"),
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("Le film figure dans les films vus", function () {',
            "    const json = pm.response.json();",
            "    const movieId = Number(pm.collectionVariables.get(\"movieId\"));",
            "    pm.expect(json.content.some(m => m.idMovie === movieId)).to.be.true;",
            "});",
        ],
    }),
    request({
        name: "Retirer un film vu",
        method: "DELETE",
        url: "{{baseUrl}}/watched/{{movieId}}",
        auth: bearer("tokenUser"),
        tests: [
            'pm.test("Statut 204 No Content", function () {',
            "    pm.response.to.have.status(204);",
            "});",
        ],
    }),
]);

// ============================================================
// Folder 5 : Favoris
// ============================================================
const favoritesFolder = folder("5. Favoris", [
    request({
        name: "Voir mes favoris (avant ajout)",
        method: "GET",
        url: "{{baseUrl}}/favorites",
        auth: bearer("tokenUser"),
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("Les favoris sont une liste", function () {',
            '    pm.expect(pm.response.json()).to.be.an("array");',
            "});",
        ],
    }),
    request({
        name: "Ajouter un favori",
        method: "POST",
        url: "{{baseUrl}}/favorites",
        auth: bearer("tokenUser"),
        body: { idMovie: "{{movieId}}", positionUserFavorite: 1 },
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("Le favori est enregistre a la position 1", function () {',
            "    const json = pm.response.json();",
            "    pm.expect(json.idMovie).to.eql(Number(pm.collectionVariables.get(\"movieId\")));",
            "    pm.expect(json.positionUserFavorite).to.eql(1);",
            "});",
        ],
    }),
    request({
        name: "Verifier mes favoris",
        method: "GET",
        url: "{{baseUrl}}/favorites",
        auth: bearer("tokenUser"),
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("Le film figure dans mes favoris", function () {',
            "    const json = pm.response.json();",
            "    const movieId = Number(pm.collectionVariables.get(\"movieId\"));",
            "    pm.expect(json.some(f => f.idMovie === movieId && f.positionUserFavorite === 1)).to.be.true;",
            "});",
        ],
    }),
    request({
        name: "Retirer un favori",
        method: "DELETE",
        url: "{{baseUrl}}/favorites/{{movieId}}",
        auth: bearer("tokenUser"),
        tests: [
            'pm.test("Statut 204 No Content", function () {',
            "    pm.response.to.have.status(204);",
            "});",
        ],
    }),
]);

// ============================================================
// Folder 6 : Reviews
// ============================================================
const reviewsFolder = folder("6. Reviews", [
    request({
        name: "Publier une critique",
        method: "POST",
        url: "{{baseUrl}}/movies/{{movieId}}/reviews",
        auth: bearer("tokenUser"),
        body: { ratingReview: 8, contentReview: "Super film, teste via Postman." },
        tests: [
            'pm.test("Statut 201 Created", function () {',
            "    pm.response.to.have.status(201);",
            "});",
            "",
            'pm.test("La critique est creee", function () {',
            "    const json = pm.response.json();",
            "    pm.expect(json.idMovie).to.eql(Number(pm.collectionVariables.get(\"movieId\")));",
            "    pm.expect(json.ratingReview).to.eql(8);",
            "    pm.expect(json.likeCount).to.eql(0);",
            '    pm.collectionVariables.set("reviewId", String(json.idReview));',
            "});",
        ],
    }),
    request({
        name: "Lister les critiques d'un film",
        method: "GET",
        url: "{{baseUrl}}/movies/{{movieId}}/reviews",
        auth: bearer("tokenUser"),
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("La critique publiee apparait dans la liste", function () {',
            "    const json = pm.response.json();",
            "    const reviewId = Number(pm.collectionVariables.get(\"reviewId\"));",
            "    pm.expect(json.content.some(r => r.idReview === reviewId)).to.be.true;",
            "});",
        ],
    }),
    request({
        name: "Modifier ma critique",
        method: "PUT",
        url: "{{baseUrl}}/reviews/{{reviewId}}",
        auth: bearer("tokenUser"),
        body: { ratingReview: 9, contentReview: "Encore mieux a la revision." },
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("La note est mise a jour", function () {',
            "    const json = pm.response.json();",
            "    pm.expect(json.ratingReview).to.eql(9);",
            "});",
        ],
    }),
    request({
        name: "Aimer une critique (autre utilisateur)",
        method: "POST",
        url: "{{baseUrl}}/reviews/{{reviewId}}/like",
        auth: bearer("tokenUser2"),
        tests: [
            'pm.test("Statut 204 No Content", function () {',
            "    pm.response.to.have.status(204);",
            "});",
        ],
    }),
    request({
        name: "Verifier le compteur de likes",
        method: "GET",
        url: "{{baseUrl}}/movies/{{movieId}}/reviews",
        auth: bearer("tokenUser"),
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("Le like est comptabilise", function () {',
            "    const json = pm.response.json();",
            "    const reviewId = Number(pm.collectionVariables.get(\"reviewId\"));",
            "    const review = json.content.find(r => r.idReview === reviewId);",
            "    pm.expect(review.likeCount).to.eql(1);",
            "});",
        ],
    }),
    request({
        name: "Retirer un like",
        method: "DELETE",
        url: "{{baseUrl}}/reviews/{{reviewId}}/like",
        auth: bearer("tokenUser2"),
        tests: [
            'pm.test("Statut 204 No Content", function () {',
            "    pm.response.to.have.status(204);",
            "});",
        ],
    }),
    request({
        name: "Signaler une critique",
        method: "POST",
        url: "{{baseUrl}}/reviews/{{reviewId}}/report",
        auth: bearer("tokenUser2"),
        body: { reasonReviewReport: "Contenu inapproprie" },
        tests: [
            'pm.test("Statut 204 No Content", function () {',
            "    pm.response.to.have.status(204);",
            "});",
        ],
    }),
    request({
        name: "Modifier la critique d'un autre utilisateur (refuse)",
        method: "PUT",
        url: "{{baseUrl}}/reviews/{{reviewId}}",
        auth: bearer("tokenUser2"),
        body: { ratingReview: 1, contentReview: "Tentative non autorisee" },
        tests: [
            'pm.test("Statut 403 Forbidden", function () {',
            "    pm.response.to.have.status(403);",
            "});",
        ],
    }),
    request({
        name: "Supprimer la critique d'un autre utilisateur (refuse)",
        method: "DELETE",
        url: "{{baseUrl}}/reviews/{{reviewId}}",
        auth: bearer("tokenUser2"),
        tests: [
            'pm.test("Statut 403 Forbidden", function () {',
            "    pm.response.to.have.status(403);",
            "});",
        ],
    }),
]);

// ============================================================
// Folder 7 : Administration
// ============================================================
const adminFolder = folder("7. Administration", [
    request({
        name: "Profil de l'administrateur",
        method: "GET",
        url: "{{baseUrl}}/users/me",
        auth: bearer("tokenAdmin"),
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("Le compte connecte est bien un administrateur", function () {',
            "    const json = pm.response.json();",
            '    pm.expect(json.roleUser).to.eql("ADMIN");',
            '    pm.collectionVariables.set("adminId", String(json.idUser));',
            "});",
        ],
    }),
    request({
        name: "Liste des utilisateurs - acces refuse pour un non-admin",
        method: "GET",
        url: "{{baseUrl}}/admin/users",
        auth: bearer("tokenUser"),
        tests: [
            'pm.test("Statut 403 Forbidden", function () {',
            "    pm.response.to.have.status(403);",
            "});",
        ],
    }),
    request({
        name: "Liste des utilisateurs (admin)",
        method: "GET",
        url: "{{baseUrl}}/admin/users?size=50",
        auth: bearer("tokenAdmin"),
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("L\'utilisateur de test figure dans la liste", function () {',
            "    const json = pm.response.json();",
            "    const userId = Number(pm.collectionVariables.get(\"userId\"));",
            "    const user = json.content.find(u => u.idUser === userId);",
            "    pm.expect(user).to.not.be.undefined;",
            '    pm.expect(user).to.have.property("enabledUser", true);',
            "});",
        ],
    }),
    request({
        name: "Promouvoir un utilisateur en ADMIN",
        method: "PUT",
        url: "{{baseUrl}}/admin/users/{{userId}}/role",
        auth: bearer("tokenAdmin"),
        body: { roleUser: "ADMIN" },
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("Le role est passe a ADMIN", function () {',
            "    const json = pm.response.json();",
            '    pm.expect(json.roleUser).to.eql("ADMIN");',
            "});",
        ],
    }),
    request({
        name: "Retrograder l'utilisateur en USER",
        method: "PUT",
        url: "{{baseUrl}}/admin/users/{{userId}}/role",
        auth: bearer("tokenAdmin"),
        body: { roleUser: "USER" },
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("Le role est revenu a USER", function () {',
            "    const json = pm.response.json();",
            '    pm.expect(json.roleUser).to.eql("USER");',
            "});",
        ],
    }),
    request({
        name: "Role invalide refuse",
        method: "PUT",
        url: "{{baseUrl}}/admin/users/{{userId}}/role",
        auth: bearer("tokenAdmin"),
        body: { roleUser: "SUPERADMIN" },
        tests: [
            'pm.test("Statut 400 Bad Request", function () {',
            "    pm.response.to.have.status(400);",
            "});",
        ],
    }),
    request({
        name: "Un admin ne peut pas changer son propre role",
        method: "PUT",
        url: "{{baseUrl}}/admin/users/{{adminId}}/role",
        auth: bearer("tokenAdmin"),
        body: { roleUser: "USER" },
        tests: [
            'pm.test("Statut 400 Bad Request", function () {',
            "    pm.response.to.have.status(400);",
            "});",
            "",
            'pm.test("Message explicite", function () {',
            '    pm.expect(pm.response.text()).to.include("propre role");',
            "});",
        ],
    }),
    request({
        name: "Bloquer un utilisateur",
        method: "POST",
        url: "{{baseUrl}}/admin/users/{{user2Id}}/block",
        auth: bearer("tokenAdmin"),
        tests: [
            'pm.test("Statut 204 No Content", function () {',
            "    pm.response.to.have.status(204);",
            "});",
        ],
    }),
    request({
        name: "Connexion refusee pour un compte bloque",
        method: "POST",
        url: "{{baseUrl}}/auth/login",
        body: { emailUser: "{{user2Email}}", passwordUser: "{{user2Password}}" },
        tests: [
            'pm.test("Statut 403 Forbidden", function () {',
            "    pm.response.to.have.status(403);",
            "});",
            "",
            'pm.test("Message indique que le compte est bloque", function () {',
            '    pm.expect(pm.response.text()).to.include("bloque");',
            "});",
        ],
    }),
    request({
        name: "Jeton existant invalide apres blocage",
        method: "GET",
        url: "{{baseUrl}}/users/me",
        auth: bearer("tokenUser2"),
        tests: [
            'pm.test("Statut 403 Forbidden (jeton immediatement invalide)", function () {',
            "    pm.response.to.have.status(403);",
            "});",
        ],
    }),
    request({
        name: "Debloquer un utilisateur",
        method: "DELETE",
        url: "{{baseUrl}}/admin/users/{{user2Id}}/block",
        auth: bearer("tokenAdmin"),
        tests: [
            'pm.test("Statut 204 No Content", function () {',
            "    pm.response.to.have.status(204);",
            "});",
        ],
    }),
    request({
        name: "Connexion a nouveau possible apres deblocage",
        method: "POST",
        url: "{{baseUrl}}/auth/login",
        body: { emailUser: "{{user2Email}}", passwordUser: "{{user2Password}}" },
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("Un nouveau token est retourne", function () {',
            "    const json = pm.response.json();",
            '    pm.collectionVariables.set("tokenUser2", json.token);',
            "});",
        ],
    }),
    request({
        name: "Un admin ne peut pas se bloquer lui-meme",
        method: "POST",
        url: "{{baseUrl}}/admin/users/{{adminId}}/block",
        auth: bearer("tokenAdmin"),
        tests: [
            'pm.test("Statut 400 Bad Request", function () {',
            "    pm.response.to.have.status(400);",
            "});",
            "",
            'pm.test("Message explicite", function () {',
            '    pm.expect(pm.response.text()).to.include("vous-meme");',
            "});",
        ],
    }),
    request({
        name: "Liste des signalements (admin)",
        method: "GET",
        url: "{{baseUrl}}/admin/reports",
        auth: bearer("tokenAdmin"),
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("Le signalement de la critique de test apparait", function () {',
            "    const json = pm.response.json();",
            "    const reviewId = Number(pm.collectionVariables.get(\"reviewId\"));",
            "    const user2Id = Number(pm.collectionVariables.get(\"user2Id\"));",
            "    const report = json.content.find(r => r.idReview === reviewId && r.idReporter === user2Id);",
            "    pm.expect(report).to.not.be.undefined;",
            '    pm.expect(report.reasonReviewReport).to.eql("Contenu inapproprie");',
            "});",
        ],
    }),
    request({
        name: "Rejeter un signalement",
        method: "DELETE",
        url: "{{baseUrl}}/admin/reports/{{reviewId}}/{{user2Id}}",
        auth: bearer("tokenAdmin"),
        tests: [
            'pm.test("Statut 204 No Content", function () {',
            "    pm.response.to.have.status(204);",
            "});",
        ],
    }),
    request({
        name: "Signalement deja traite",
        method: "DELETE",
        url: "{{baseUrl}}/admin/reports/{{reviewId}}/{{user2Id}}",
        auth: bearer("tokenAdmin"),
        tests: [
            'pm.test("Statut 404 Not Found", function () {',
            "    pm.response.to.have.status(404);",
            "});",
        ],
    }),
    request({
        name: "Import de films TMDB - acces refuse pour un non-admin",
        method: "POST",
        url: "{{baseUrl}}/admin/movies/import?list=popular&pages=1",
        auth: bearer("tokenUser"),
        tests: [
            'pm.test("Statut 403 Forbidden", function () {',
            "    pm.response.to.have.status(403);",
            "});",
        ],
    }),
    request({
        name: "Import de films depuis TMDB",
        method: "POST",
        url: "{{baseUrl}}/admin/movies/import?list=popular&pages=1",
        auth: bearer("tokenAdmin"),
        tests: [
            'pm.test("Statut 200 OK", function () {',
            "    pm.response.to.have.status(200);",
            "});",
            "",
            'pm.test("Le resultat d\'import contient des compteurs", function () {',
            "    const json = pm.response.json();",
            '    pm.expect(json.genresSynced).to.be.a("number");',
            '    pm.expect(json.moviesCreated).to.be.a("number");',
            '    pm.expect(json.moviesUpdated).to.be.a("number");',
            "});",
        ],
    }),
]);

// ============================================================
// Folder 8 : Nettoyage
// ============================================================
const cleanupFolder = folder("8. Nettoyage", [
    request({
        name: "Supprimer la critique de test",
        method: "DELETE",
        url: "{{baseUrl}}/reviews/{{reviewId}}",
        auth: bearer("tokenUser"),
        tests: [
            'pm.test("Statut 204 No Content", function () {',
            "    pm.response.to.have.status(204);",
            "});",
        ],
    }),
]);

// ============================================================
// Assemblage de la collection
// ============================================================
const collection = {
    info: {
        _postman_id: crypto.randomUUID(),
        name: "CineScope API - Phase 2 (Tests API)",
        description:
            "Suite de tests Postman couvrant l'ensemble de l'API CineScope : Authentification, Utilisateurs, Films, Watchlist, Favoris, Reviews et Administration.\n\nChaque execution cree deux nouveaux utilisateurs de test (emails horodates) afin de pouvoir relancer la collection plusieurs fois sans conflit.",
        schema: "https://schema.getpostman.com/json/collection/v2.1.0/collection.json",
    },
    item: [
        authFolder,
        usersFolder,
        moviesFolder,
        watchlistFolder,
        favoritesFolder,
        reviewsFolder,
        adminFolder,
        cleanupFolder,
    ],
    variable: [
        { key: "baseUrl", value: "http://localhost:8080/api", type: "string" },
        { key: "adminEmail", value: "admintest@example.com", type: "string" },
        { key: "adminPassword", value: "adminpass123", type: "string" },
        { key: "tokenUser", value: "", type: "string" },
        { key: "tokenUser2", value: "", type: "string" },
        { key: "tokenAdmin", value: "", type: "string" },
        { key: "userEmail", value: "", type: "string" },
        { key: "userUsername", value: "", type: "string" },
        { key: "userPassword", value: "", type: "string" },
        { key: "user2Email", value: "", type: "string" },
        { key: "user2Username", value: "", type: "string" },
        { key: "user2Password", value: "", type: "string" },
        { key: "userId", value: "", type: "string" },
        { key: "user2Id", value: "", type: "string" },
        { key: "adminId", value: "", type: "string" },
        { key: "movieId", value: "", type: "string" },
        { key: "movieId2", value: "", type: "string" },
        { key: "genreId", value: "", type: "string" },
        { key: "movieYear", value: "", type: "string" },
        { key: "reviewId", value: "", type: "string" },
    ],
};

const environment = {
    id: crypto.randomUUID(),
    name: "CineScope - Local",
    values: [{ key: "baseUrl", value: "http://localhost:8080/api", type: "default", enabled: true }],
    _postman_variable_scope: "environment",
};

fs.writeFileSync(path.join(__dirname, "CineScope.postman_collection.json"), JSON.stringify(collection, null, 4));
fs.writeFileSync(path.join(__dirname, "CineScope.postman_environment.json"), JSON.stringify(environment, null, 4));

console.log("Collection et environnement Postman generes avec succes.");
