package be.cinescope.cinescope_backend.Services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import be.cinescope.cinescope_backend.Model.BL.ActivityType;
import be.cinescope.cinescope_backend.Model.BL.Movie;
import be.cinescope.cinescope_backend.Model.BL.Review;
import be.cinescope.cinescope_backend.Model.BL.User;
import be.cinescope.cinescope_backend.Model.IntermediateTable.ReviewLike;
import be.cinescope.cinescope_backend.Model.IntermediateTable.ReviewLikeKey;
import be.cinescope.cinescope_backend.Model.IntermediateTable.ReviewReport;
import be.cinescope.cinescope_backend.Model.IntermediateTable.ReviewReportKey;
import be.cinescope.cinescope_backend.Model.Repositories.MovieRepository;
import be.cinescope.cinescope_backend.Model.IntermediateTable.UserMovieWatchedKey;
import be.cinescope.cinescope_backend.Model.Repositories.ReviewLikeRepository;
import be.cinescope.cinescope_backend.Model.Repositories.ReviewReportRepository;
import be.cinescope.cinescope_backend.Model.Repositories.ReviewRepository;
import be.cinescope.cinescope_backend.Model.Repositories.UserMovieWatchedRepository;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final MovieRepository movieRepository;
    private final ReviewLikeRepository reviewLikeRepository;
    private final ReviewReportRepository reviewReportRepository;
    private final UserMovieWatchedRepository watchedRepository;
    private final WatchedService watchedService;
    private final ActivityService activityService;

    public ReviewService(ReviewRepository reviewRepository, MovieRepository movieRepository,
            ReviewLikeRepository reviewLikeRepository, ReviewReportRepository reviewReportRepository,
            UserMovieWatchedRepository watchedRepository, WatchedService watchedService,
            ActivityService activityService) {
        this.reviewRepository = reviewRepository;
        this.movieRepository = movieRepository;
        this.reviewLikeRepository = reviewLikeRepository;
        this.reviewReportRepository = reviewReportRepository;
        this.watchedRepository = watchedRepository;
        this.watchedService = watchedService;
        this.activityService = activityService;
    }

    public Page<Review> getReviewsForMovie(Integer idMovie, Pageable pageable) {
        if (!movieRepository.existsById(idMovie)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Film introuvable.");
        }
        return reviewRepository.findByMovie_IdMovie(idMovie, pageable);
    }

    public Review createReview(User user, Integer idMovie, Float rating, String content) {
        Movie movie = movieRepository.findById(idMovie)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Film introuvable."));

        // Un utilisateur ne peut ecrire qu'une seule critique par film.
        if (reviewRepository.findByUser_IdUserAndMovie_IdMovie(user.getIdUser(), idMovie).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Vous avez deja publie une critique pour ce film. Modifiez-la plutot.");
        }

        // Ecrire une critique marque automatiquement le film comme vu.
        watchedService.ensureWatched(user, movie);
        Review saved = reviewRepository.save(new Review(user, movie, rating, content));
        // La note de la critique est reportee dans l'entree user_movie_watched.
        syncRatingToWatched(user.getIdUser(), idMovie, rating);
        activityService.recordActivity(user, ActivityType.REVIEW_CREATED, movie);
        return saved;
    }

    public Review updateReview(User user, Integer idReview, Float rating, String content) {
        Review review = getOwnedReview(user, idReview);
        review.setRatingReview(rating);
        review.setContentReview(content);
        Review saved = reviewRepository.save(review);
        syncRatingToWatched(user.getIdUser(), review.getMovie().getIdMovie(), rating);
        return saved;
    }

    // Maintient la note dans user_movie_watched synchronisee avec la note de la critique.
    private void syncRatingToWatched(Integer idUser, Integer idMovie, Float rating) {
        UserMovieWatchedKey key = new UserMovieWatchedKey(idUser, idMovie);
        watchedRepository.findById(key).ifPresent(entry -> {
            entry.setRatingUserMovieWatched(rating);
            watchedRepository.save(entry);
        });
    }

    // La suppression est autorisee pour le proprietaire de la critique ou un administrateur.
    public void deleteReview(User user, Integer idReview) {
        Review review = reviewRepository.findById(idReview)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Critique introuvable."));

        boolean isOwner = review.getUser().getIdUser().equals(user.getIdUser());
        boolean isAdmin = "ADMIN".equals(user.getRoleUser());
        if (!isOwner && !isAdmin) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Vous ne pouvez pas supprimer cette critique.");
        }

        reviewRepository.delete(review);
    }

    public void likeReview(User user, Integer idReview) {
        Review review = reviewRepository.findById(idReview)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Critique introuvable."));

        ReviewLikeKey key = new ReviewLikeKey(user.getIdUser(), idReview);
        if (reviewLikeRepository.existsById(key)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Vous avez deja aime cette critique.");
        }

        reviewLikeRepository.save(new ReviewLike(user, review));
    }

    public void unlikeReview(User user, Integer idReview) {
        ReviewLikeKey key = new ReviewLikeKey(user.getIdUser(), idReview);
        if (!reviewLikeRepository.existsById(key)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Vous n'avez pas aime cette critique.");
        }
        reviewLikeRepository.deleteById(key);
    }

    public void reportReview(User user, Integer idReview, String reason) {
        Review review = reviewRepository.findById(idReview)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Critique introuvable."));

        // Un utilisateur ne peut pas signaler sa propre critique.
        if (review.getUser().getIdUser().equals(user.getIdUser())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Vous ne pouvez pas signaler votre propre critique.");
        }

        ReviewReportKey key = new ReviewReportKey(user.getIdUser(), idReview);
        if (reviewReportRepository.existsById(key)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Vous avez deja signale cette critique.");
        }

        reviewReportRepository.save(new ReviewReport(user, review, reason));
    }

    public long getLikeCount(Integer idReview) {
        return reviewLikeRepository.countByReview_IdReview(idReview);
    }

    // Charge la critique et verifie que l'utilisateur en est bien le proprietaire.
    private Review getOwnedReview(User user, Integer idReview) {
        Review review = reviewRepository.findById(idReview)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Critique introuvable."));

        if (!review.getUser().getIdUser().equals(user.getIdUser())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Vous ne pouvez modifier que vos propres critiques.");
        }

        return review;
    }
}
