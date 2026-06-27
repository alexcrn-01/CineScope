package be.cinescope.cinescope_backend.Model.IntermediateTable;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class MovieCastKey implements Serializable {

    @Column(name = "id_movie")
    private Integer idMovie;

    @Column(name = "id_person")
    private Integer idPerson;

    public MovieCastKey() {
    }

    public MovieCastKey(Integer idMovie, Integer idPerson) {
        this.idMovie = idMovie;
        this.idPerson = idPerson;
    }

    public Integer getIdMovie() {
        return idMovie;
    }

    public void setIdMovie(Integer idMovie) {
        this.idMovie = idMovie;
    }

    public Integer getIdPerson() {
        return idPerson;
    }

    public void setIdPerson(Integer idPerson) {
        this.idPerson = idPerson;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((idMovie == null) ? 0 : idMovie.hashCode());
        result = prime * result + ((idPerson == null) ? 0 : idPerson.hashCode());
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
        MovieCastKey other = (MovieCastKey) obj;
        if (idMovie == null) {
            if (other.idMovie != null)
                return false;
        } else if (!idMovie.equals(other.idMovie))
            return false;
        if (idPerson == null) {
            if (other.idPerson != null)
                return false;
        } else if (!idPerson.equals(other.idPerson))
            return false;
        return true;
    }
}
