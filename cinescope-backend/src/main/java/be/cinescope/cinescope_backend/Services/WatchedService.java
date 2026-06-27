package be.cinescope.cinescope_backend.Services;

import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import be.cinescope.cinescope_backend.Model.BL.ActivityType;
import be.cinescope.cinescope_backend.Model.BL.Movie;
import be.cinescope.cinescope_backend.Model.BL.User;
import be.cinescope.cinescope_backend.Model.IntermediateTable.UserMovieWatched;
import be.cinescope.cinescope_backend.Model.IntermediateTable.UserMovieWatchedKey;
import be.cinescope.cinescope_backend.Model.Repositories.MovieRepository;
import be.cinescope.cinescope_backend.Model.Repositories.ReviewRepository;
import be.cinescope.cinescope_backend.Model.Repositories.UserMovieWatchedRepository;

@Service
public class WatchedService {

    private final UserMovieWatchedRepository userMovieWatchedRepository;
    private final MovieRepository movieRepository;
    private final ReviewRepository reviewRepository;
    private final ActivityService activityService;

    public WatchedService(UserMovieWatchedRepository userMovieWatchedRepository, MovieRepository movieRepository,
            ReviewRepository reviewRepository, ActivityService activityService) {
        this.userMovieWatchedRepository = userMovieWatchedRepository;
        this.movieRepository = movieRepository;
        this.reviewRepository = reviewRepository;
        this.activityService = activityService;
    }

    public Page<UserMovieWatched> getWatched(Integer idUser, Pageable pageable) {
        return userMovieWatchedRepository.findByUser_IdUser(idUser, pageable);
    }

    public UserMovieWatched markAsWatched(User user, Integer idMovie, LocalDate watchedDate) {
        Movie movie = movieRepository.findById(idMovie)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Film introuvable."));

        UserMovieWatchedKey key = new UserMovieWatchedKey(user.getIdUser(), idMovie);
        boolean isNewEntry = !userMovieWatchedRepository.existsById(key);
        UserMovieWatched entry = userMovieWatchedRepository.findById(key)
                .orElseGet(() -> new UserMovieWatched(user, movie));

        if (watchedDate != null) {
            entry.setWatchedDateUserMovieWatched(watchedDate);
        }

        UserMovieWatched saved = userMovieWatchedRepository.save(entry);

        if (isNewEntry) {
            activityService.recordActivity(user, ActivityType.WATCHED_ADDED, movie);
        }

        return saved;
    }

    public void ensureWatched(User user, Movie movie) {
        UserMovieWatchedKey key = new UserMovieWatchedKey(user.getIdUser(), movie.getIdMovie());
        if (!userMovieWatchedRepository.existsById(key)) {
            userMovieWatchedRepository.save(new UserMovieWatched(user, movie));
        }
    }

    public void removeWatched(User user, Integer idMovie) {
        UserMovieWatchedKey key = new UserMovieWatchedKey(user.getIdUser(), idMovie);
        if (!userMovieWatchedRepository.existsById(key)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Ce film n'est pas dans vos films vus.");
        }

        if (reviewRepository.findByUser_IdUserAndMovie_IdMovie(user.getIdUser(), idMovie).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Vous avez note ce film. Supprimez votre critique avant de le retirer de vos films vus.");
        }

        userMovieWatchedRepository.deleteById(key);
    }
}
