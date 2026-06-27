package be.cinescope.cinescope_backend.Controllers;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import be.cinescope.cinescope_backend.Controllers.DTO.PageResponse;
import be.cinescope.cinescope_backend.Controllers.DTO.ReportRequest;
import be.cinescope.cinescope_backend.Controllers.DTO.ReviewRequest;
import be.cinescope.cinescope_backend.Controllers.DTO.ReviewResponse;
import be.cinescope.cinescope_backend.Model.BL.Review;
import be.cinescope.cinescope_backend.Services.ReviewService;
import be.cinescope.cinescope_backend.security.CustomUserDetails;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping("/movies/{movieId}/reviews")
    public PageResponse<ReviewResponse> getMovieReviews(@PathVariable Integer movieId,
            @PageableDefault(size = 20, sort = "createdAtReview", direction = Sort.Direction.DESC) Pageable pageable) {
        return PageResponse.from(reviewService.getReviewsForMovie(movieId, pageable)
                .map(review -> ReviewResponse.from(review, reviewService.getLikeCount(review.getIdReview()))));
    }

    @PostMapping("/movies/{movieId}/reviews")
    @ResponseStatus(HttpStatus.CREATED)
    public ReviewResponse createReview(@AuthenticationPrincipal CustomUserDetails principal,
            @PathVariable Integer movieId, @Valid @RequestBody ReviewRequest request) {
        Review review = reviewService.createReview(principal.getUser(), movieId, request.getRatingReview(),
                request.getContentReview());
        return ReviewResponse.from(review, 0);
    }

    @PutMapping("/reviews/{id}")
    public ReviewResponse updateReview(@AuthenticationPrincipal CustomUserDetails principal,
            @PathVariable Integer id, @Valid @RequestBody ReviewRequest request) {
        Review review = reviewService.updateReview(principal.getUser(), id, request.getRatingReview(),
                request.getContentReview());
        return ReviewResponse.from(review, reviewService.getLikeCount(id));
    }

    @DeleteMapping("/reviews/{id}")
    public ResponseEntity<Void> deleteReview(@AuthenticationPrincipal CustomUserDetails principal,
            @PathVariable Integer id) {
        reviewService.deleteReview(principal.getUser(), id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/reviews/{id}/like")
    public ResponseEntity<Void> likeReview(@AuthenticationPrincipal CustomUserDetails principal,
            @PathVariable Integer id) {
        reviewService.likeReview(principal.getUser(), id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/reviews/{id}/like")
    public ResponseEntity<Void> unlikeReview(@AuthenticationPrincipal CustomUserDetails principal,
            @PathVariable Integer id) {
        reviewService.unlikeReview(principal.getUser(), id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/reviews/{id}/report")
    public ResponseEntity<Void> reportReview(@AuthenticationPrincipal CustomUserDetails principal,
            @PathVariable Integer id, @RequestBody(required = false) ReportRequest request) {
        String reason = request == null ? null : request.getReasonReviewReport();
        reviewService.reportReview(principal.getUser(), id, reason);
        return ResponseEntity.noContent().build();
    }
}
