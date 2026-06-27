package be.cinescope.cinescope_backend.Controllers.DTO;

import java.time.LocalDateTime;

import be.cinescope.cinescope_backend.Model.BL.Review;
import be.cinescope.cinescope_backend.Model.IntermediateTable.ReviewReport;

public class ReviewReportResponse {

    private Integer idReporter;
    private String usernameReporter;
    private String reasonReviewReport;
    private LocalDateTime createdAtReviewReport;

    private Integer idReview;
    private Float ratingReview;
    private String contentReview;
    private Integer idReviewAuthor;
    private String usernameReviewAuthor;
    private Integer idMovie;
    private String titleMovie;

    public static ReviewReportResponse from(ReviewReport report) {
        ReviewReportResponse response = new ReviewReportResponse();
        response.idReporter = report.getUser().getIdUser();
        response.usernameReporter = report.getUser().getUsernameUser();
        response.reasonReviewReport = report.getReasonReviewReport();
        response.createdAtReviewReport = report.getCreatedAtReviewReport();

        Review review = report.getReview();
        response.idReview = review.getIdReview();
        response.ratingReview = review.getRatingReview();
        response.contentReview = review.getContentReview();
        response.idReviewAuthor = review.getUser().getIdUser();
        response.usernameReviewAuthor = review.getUser().getUsernameUser();
        response.idMovie = review.getMovie().getIdMovie();
        response.titleMovie = review.getMovie().getTitleMovie();
        return response;
    }

    public Integer getIdReporter() {
        return idReporter;
    }

    public void setIdReporter(Integer idReporter) {
        this.idReporter = idReporter;
    }

    public String getUsernameReporter() {
        return usernameReporter;
    }

    public void setUsernameReporter(String usernameReporter) {
        this.usernameReporter = usernameReporter;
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

    public Integer getIdReview() {
        return idReview;
    }

    public void setIdReview(Integer idReview) {
        this.idReview = idReview;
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

    public Integer getIdReviewAuthor() {
        return idReviewAuthor;
    }

    public void setIdReviewAuthor(Integer idReviewAuthor) {
        this.idReviewAuthor = idReviewAuthor;
    }

    public String getUsernameReviewAuthor() {
        return usernameReviewAuthor;
    }

    public void setUsernameReviewAuthor(String usernameReviewAuthor) {
        this.usernameReviewAuthor = usernameReviewAuthor;
    }

    public Integer getIdMovie() {
        return idMovie;
    }

    public void setIdMovie(Integer idMovie) {
        this.idMovie = idMovie;
    }

    public String getTitleMovie() {
        return titleMovie;
    }

    public void setTitleMovie(String titleMovie) {
        this.titleMovie = titleMovie;
    }
}
