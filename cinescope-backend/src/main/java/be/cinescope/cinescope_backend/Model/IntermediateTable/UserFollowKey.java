package be.cinescope.cinescope_backend.Model.IntermediateTable;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class UserFollowKey implements Serializable {

    @Column(name = "id_follower")
    private Integer idFollower;

    @Column(name = "id_followed")
    private Integer idFollowed;

    public UserFollowKey() {
    }

    public UserFollowKey(Integer idFollower, Integer idFollowed) {
        this.idFollower = idFollower;
        this.idFollowed = idFollowed;
    }

    public Integer getIdFollower() {
        return idFollower;
    }

    public void setIdFollower(Integer idFollower) {
        this.idFollower = idFollower;
    }

    public Integer getIdFollowed() {
        return idFollowed;
    }

    public void setIdFollowed(Integer idFollowed) {
        this.idFollowed = idFollowed;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((idFollower == null) ? 0 : idFollower.hashCode());
        result = prime * result + ((idFollowed == null) ? 0 : idFollowed.hashCode());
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
        UserFollowKey other = (UserFollowKey) obj;
        if (idFollower == null) {
            if (other.idFollower != null)
                return false;
        } else if (!idFollower.equals(other.idFollower))
            return false;
        if (idFollowed == null) {
            if (other.idFollowed != null)
                return false;
        } else if (!idFollowed.equals(other.idFollowed))
            return false;
        return true;
    }
}
