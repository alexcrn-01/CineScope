package be.cinescope.cinescope_backend.Model.IntermediateTable;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class MovieGenreKey implements Serializable {

    @Column(name = "id_movie")
    private Integer idMovie;

    @Column(name = "id_genre")
    private Integer idGenre;

    public MovieGenreKey() {
    }

    public MovieGenreKey(Integer idMovie, Integer idGenre) {
        this.idMovie = idMovie;
        this.idGenre = idGenre;
    }

    public Integer getIdMovie() {
        return idMovie;
    }

    public void setIdMovie(Integer idMovie) {
        this.idMovie = idMovie;
    }

    public Integer getIdGenre() {
        return idGenre;
    }

    public void setIdGenre(Integer idGenre) {
        this.idGenre = idGenre;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((idMovie == null) ? 0 : idMovie.hashCode());
        result = prime * result + ((idGenre == null) ? 0 : idGenre.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        MovieGenreKey other = (MovieGenreKey) obj;
        if (idMovie == null) {
            if (other.idMovie != null)
                return false;
        } else if (!idMovie.equals(other.idMovie))
            return false;
        if (idGenre == null) {
            if (other.idGenre != null)
                return false;
        } else if (!idGenre.equals(other.idGenre))
            return false;
        return true;
    }
}
