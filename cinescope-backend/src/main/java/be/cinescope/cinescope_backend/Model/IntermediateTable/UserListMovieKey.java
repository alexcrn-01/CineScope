package be.cinescope.cinescope_backend.Model.IntermediateTable;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class UserListMovieKey implements Serializable {

    @Column(name = "id_list")
    private Integer idList;

    @Column(name = "id_movie")
    private Integer idMovie;

    public UserListMovieKey() {
    }

    public UserListMovieKey(Integer idList, Integer idMovie) {
        this.idList = idList;
        this.idMovie = idMovie;
    }

    public Integer getIdList() {
        return idList;
    }

    public void setIdList(Integer idList) {
        this.idList = idList;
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
        result = prime * result + ((idList == null) ? 0 : idList.hashCode());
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
        UserListMovieKey other = (UserListMovieKey) obj;
        if (idList == null) {
            if (other.idList != null)
                return false;
        } else if (!idList.equals(other.idList))
            return false;
        if (idMovie == null) {
            if (other.idMovie != null)
                return false;
        } else if (!idMovie.equals(other.idMovie))
            return false;
        return true;
    }
}
