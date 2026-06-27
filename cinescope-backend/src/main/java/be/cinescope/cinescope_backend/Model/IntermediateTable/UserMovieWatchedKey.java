package be.cinescope.cinescope_backend.Model.IntermediateTable;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class UserMovieWatchedKey implements Serializable {

    @Column(name = "id_user")
    private Integer idUser;

    @Column(name = "id_movie")
    private Integer idMovie;

    public UserMovieWatchedKey() {
    }

    public UserMovieWatchedKey(Integer idUser, Integer idMovie) {
        this.idUser = idUser;
        this.idMovie = idMovie;
    }

    public Integer getIdUser() {
        return idUser;
    }

    public void setIdUser(Integer idUser) {
        this.idUser = idUser;
    }

    public Integer getIdMovie() {
        return idMovie;
    }

    public void setIdMovie(Integer idMovie) {
        this.idMovie = idMovie;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((idUser == null) ? 0 : idUser.hashCode());
        result = prime * result + ((idMovie == null) ? 0 : idMovie.hashCode());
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
        UserMovieWatchedKey other = (UserMovieWatchedKey) obj;
        if (idUser == null) {
            if (other.idUser != null)
                return false;
        } else if (!idUser.equals(other.idUser))
            return false;
        if (idMovie == null) {
            if (other.idMovie != null)
                return false;
        } else if (!idMovie.equals(other.idMovie))
            return false;
        return true;
    }
}
