package be.cinescope.cinescope_backend.Model.BL;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "review", uniqueConstraints = @UniqueConstraint(name = "uk_review_user_movie", columnNames = { "id_user",
        "id_movie" }))
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_review")
    private Integer idReview;

    @ManyToOne
    @JoinColumn(name = "id_user", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    @ManyToOne
    @JoinColumn(name = "id_movie", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Movie movie;

    @Column(name = "rating_review", nullable = false)
    private Float ratingReview;

    @Column(name = "content_review", columnDefinition = "TEXT")
    private String contentReview;

    @CreationTimestamp
    @Column(name = "created_at_review", nullable = false, updatable = false)
    private LocalDateTime createdAtReview;

    @UpdateTimestamp
    @Column(name = "updated_at_review")
    private LocalDateTime updatedAtReview;

    public Review() {
    }

    public Review(User user, Movie movie, Float ratingReview, String contentReview) {
        this.user = user;
        this.movie = movie;
        this.ratingReview = ratingReview;
        this.contentReview = contentReview;
    }

    public Integer getIdReview() {
        return idReview;
    }

    public void setIdReview(Integer idReview) {
        this.idReview = idReview;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public Float getRatingReview() {
        return ratingReview;
    }

    public void setRatingReview(Float ratingReview) {
        this.ratingReview = ratingReview;
    }

    public String getContentReview() {
        return contentReview;
    }

    public void setContentReview(String contentReview) {
        this.contentReview = contentReview;
    }

    public LocalDateTime getCreatedAtReview() {
        return createdAtReview;
    }

    public void setCreatedAtReview(LocalDateTime createdAtReview) {
        this.createdAtReview = createdAtReview;
    }

    public LocalDateTime getUpdatedAtReview() {
        return updatedAtReview;
    }

    public void setUpdatedAtReview(LocalDateTime updatedAtReview) {
        this.updatedAtReview = updatedAtReview;
    }
}
