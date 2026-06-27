package be.cinescope.cinescope_backend.Controllers.DTO;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ReviewRequest {

    @NotNull
    @DecimalMin("0.0")
    @DecimalMax("10.0")
    private Float ratingReview;

    @Size(max = 5000)
    private String contentReview;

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
}
