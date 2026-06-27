package be.cinescope.cinescope_backend.Controllers.DTO;

import java.time.LocalDateTime;

import be.cinescope.cinescope_backend.Model.BL.Review;

public class ReviewResponse {

    private Integer idReview;
    private Integer idMovie;
    private Integer idUser;
    private String usernameUser;
    private Float ratingReview;
    private String contentReview;
    private LocalDateTime createdAtReview;
    private LocalDateTime updatedAtReview;
    private long likeCount;

    public static ReviewResponse from(Review review, long likeCount) {
        ReviewResponse response = new ReviewResponse();
        response.idReview = review.getIdReview();
        response.idMovie = review.getMovie().getIdMovie();
        response.idUser = review.getUser().getIdUser();
        response.usernameUser = review.getUser().getUsernameUser();
        response.ratingReview = review.getRatingReview();
        response.contentReview = review.getContentReview();
        response.createdAtReview = review.getCreatedAtReview();
        response.updatedAtReview = review.getUpdatedAtReview();
        response.likeCount = likeCount;
        return response;
    }

    public Integer getIdReview() {
        return idReview;
    }

    public Integer getIdMovie() {
        return idMovie;
    }

    public Integer getIdUser() {
        return idUser;
    }

    public String getUsernameUser() {
        return usernameUser;
    }

    public Float getRatingReview() {
        return ratingReview;
    }

    public String getContentReview() {
        return contentReview;
    }

    public LocalDateTime getCreatedAtReview() {
        return createdAtReview;
    }

    public LocalDateTime getUpdatedAtReview() {
        return updatedAtReview;
    }

    public long getLikeCount() {
        return likeCount;
    }
}
