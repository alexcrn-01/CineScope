package be.cinescope.cinescope_backend.Model.BL;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "activity")
public class Activity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_activity")
    private Integer idActivity;

    @ManyToOne
    @JoinColumn(name = "id_user", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_activity", nullable = false, length = 30)
    private ActivityType typeActivity;

    @ManyToOne
    @JoinColumn(name = "id_movie", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Movie movie;

    @CreationTimestamp
    @Column(name = "created_at_activity", nullable = false, updatable = false)
    private LocalDateTime createdAtActivity;

    public Activity() {
    }

    public Activity(User user, ActivityType typeActivity, Movie movie) {
        this.user = user;
        this.typeActivity = typeActivity;
        this.movie = movie;
    }

    public Integer getIdActivity() {
        return idActivity;
    }

    public void setIdActivity(Integer idActivity) {
        this.idActivity = idActivity;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public ActivityType getTypeActivity() {
        return typeActivity;
    }

    public void setTypeActivity(ActivityType typeActivity) {
        this.typeActivity = typeActivity;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public LocalDateTime getCreatedAtActivity() {
        return createdAtActivity;
    }

    public void setCreatedAtActivity(LocalDateTime createdAtActivity) {
        this.createdAtActivity = createdAtActivity;
    }
}
