package be.cinescope.cinescope_backend.Model.BL;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "genre")
public class Genre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_genre")
    private Integer idGenre;

    @Column(name = "tmdb_id_genre", unique = true)
    private Integer tmdbIdGenre;

    @Column(name = "name_genre", length = 100, nullable = false)
    private String nameGenre;

    public Genre() {
    }

    public Genre(String nameGenre) {
        this.nameGenre = nameGenre;
    }

    public Integer getIdGenre() {
        return idGenre;
    }

    public void setIdGenre(Integer idGenre) {
        this.idGenre = idGenre;
    }

    public Integer getTmdbIdGenre() {
        return tmdbIdGenre;
    }

    public void setTmdbIdGenre(Integer tmdbIdGenre) {
        this.tmdbIdGenre = tmdbIdGenre;
    }

    public String getNameGenre() {
        return nameGenre;
    }

    public void setNameGenre(String nameGenre) {
        this.nameGenre = nameGenre;
    }
}
