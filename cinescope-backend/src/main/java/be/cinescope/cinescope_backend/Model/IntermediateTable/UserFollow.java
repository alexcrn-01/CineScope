package be.cinescope.cinescope_backend.Model.IntermediateTable;

import be.cinescope.cinescope_backend.Model.BL.User;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_follow")
public class UserFollow {

    @EmbeddedId
    private UserFollowKey id;

    @ManyToOne
    @MapsId("idFollower")
    @JoinColumn(name = "id_follower")
    private User follower;

    @ManyToOne
    @MapsId("idFollowed")
    @JoinColumn(name = "id_followed")
    private User followed;

    public UserFollow() {
    }

    public UserFollow(User follower, User followed) {
        this.id = new UserFollowKey(follower.getIdUser(), followed.getIdUser());
        this.follower = follower;
        this.followed = followed;
    }

    public UserFollowKey getId() {
        return id;
    }

    public void setId(UserFollowKey id) {
        this.id = id;
    }

    public User getFollower() {
        return follower;
    }

    public void setFollower(User follower) {
        this.follower = follower;
    }

    public User getFollowed() {
        return followed;
    }

    public void setFollowed(User followed) {
        this.followed = followed;
    }
}
