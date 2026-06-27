package be.cinescope.cinescope_backend.Model.IntermediateTable;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;

import be.cinescope.cinescope_backend.Model.BL.Review;
import be.cinescope.cinescope_backend.Model.BL.User;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name = "review_like")
public class ReviewLike {

    @EmbeddedId
    private ReviewLikeKey id;

    @ManyToOne
    @MapsId("idUser")
    @JoinColumn(name = "id_user")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    @ManyToOne
    @MapsId("idReview")
    @JoinColumn(name = "id_review")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Review review;

    @CreationTimestamp
    @Column(name = "created_at_review_like", nullable = false, updatable = false)
    private LocalDateTime createdAtReviewLike;

    public ReviewLike() {
    }

    public ReviewLike(User user, Review review) {
        this.id = new ReviewLikeKey(user.getIdUser(), review.getIdReview());
        this.user = user;
        this.review = review;
    }

    public ReviewLikeKey getId() {
        return id;
    }

    public void setId(ReviewLikeKey id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Review getReview() {
        return review;
    }

    public void setReview(Review review) {
        this.review = review;
    }

    public LocalDateTime getCreatedAtReviewLike() {
        return createdAtReviewLike;
    }

    public void setCreatedAtReviewLike(LocalDateTime createdAtReviewLike) {
        this.createdAtReviewLike = createdAtReviewLike;
    }
}
