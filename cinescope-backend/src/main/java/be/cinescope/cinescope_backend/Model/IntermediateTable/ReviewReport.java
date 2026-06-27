package be.cinescope.cinescope_backend.Model.IntermediateTable;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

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
@Table(name = "review_report")
public class ReviewReport {

    @EmbeddedId
    private ReviewReportKey id;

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

    @Column(name = "reason_review_report", length = 255)
    private String reasonReviewReport;

    @CreationTimestamp
    @Column(name = "created_at_review_report", nullable = false, updatable = false)
    private LocalDateTime createdAtReviewReport;

    public ReviewReport() {
    }

    public ReviewReport(User user, Review review, String reasonReviewReport) {
        this.id = new ReviewReportKey(user.getIdUser(), review.getIdReview());
        this.user = user;
        this.review = review;
        this.reasonReviewReport = reasonReviewReport;
    }

    public ReviewReportKey getId() {
        return id;
    }

    public void setId(ReviewReportKey id) {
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

    public String getReasonReviewReport() {
        return reasonReviewReport;
    }

    public void setReasonReviewReport(String reasonReviewReport) {
        this.reasonReviewReport = reasonReviewReport;
    }

    public LocalDateTime getCreatedAtReviewReport() {
        return createdAtReviewReport;
    }

    public void setCreatedAtReviewReport(LocalDateTime createdAtReviewReport) {
        this.createdAtReviewReport = createdAtReviewReport;
    }
}
