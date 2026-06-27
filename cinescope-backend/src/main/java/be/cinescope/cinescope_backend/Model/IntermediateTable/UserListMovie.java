package be.cinescope.cinescope_backend.Model.IntermediateTable;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import be.cinescope.cinescope_backend.Model.BL.Movie;
import be.cinescope.cinescope_backend.Model.BL.UserList;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_list_movie")
public class UserListMovie {

    @EmbeddedId
    private UserListMovieKey id;

    @ManyToOne
    @MapsId("idList")
    @JoinColumn(name = "id_list")
    private UserList list;

    @ManyToOne
    @MapsId("idMovie")
    @JoinColumn(name = "id_movie")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Movie movie;

    @CreationTimestamp
    @Column(name = "added_at_list_movie", nullable = false, updatable = false)
    private LocalDateTime addedAtListMovie;

    public UserListMovie() {
    }

    public UserListMovie(UserList list, Movie movie) {
        this.id = new UserListMovieKey(list.getIdList(), movie.getIdMovie());
        this.list = list;
        this.movie = movie;
    }

    public UserListMovieKey getId() {
        return id;
    }

    public void setId(UserListMovieKey id) {
        this.id = id;
    }

    public UserList getList() {
        return list;
    }

    public void setList(UserList list) {
        this.list = list;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public LocalDateTime getAddedAtListMovie() {
        return addedAtListMovie;
    }

    public void setAddedAtListMovie(LocalDateTime addedAtListMovie) {
        this.addedAtListMovie = addedAtListMovie;
    }
}
