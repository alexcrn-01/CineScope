package be.cinescope.cinescope_backend.Services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import be.cinescope.cinescope_backend.Model.BL.ActivityType;
import be.cinescope.cinescope_backend.Model.BL.Movie;
import be.cinescope.cinescope_backend.Model.BL.User;
import be.cinescope.cinescope_backend.Model.IntermediateTable.UserWatchlist;
import be.cinescope.cinescope_backend.Model.IntermediateTable.UserWatchlistKey;
import be.cinescope.cinescope_backend.Model.Repositories.MovieRepository;
import be.cinescope.cinescope_backend.Model.Repositories.UserWatchlistRepository;

@Service
public class WatchlistService {

    private final UserWatchlistRepository userWatchlistRepository;
    private final MovieRepository movieRepository;
    private final ActivityService activityService;

    public WatchlistService(UserWatchlistRepository userWatchlistRepository, MovieRepository movieRepository,
            ActivityService activityService) {
        this.userWatchlistRepository = userWatchlistRepository;
        this.movieRepository = movieRepository;
        this.activityService = activityService;
    }

    public Page<UserWatchlist> getWatchlist(Integer idUser, Pageable pageable) {
        return userWatchlistRepository.findByUser_IdUser(idUser, pageable);
    }

    public UserWatchlist addToWatchlist(User user, Integer idMovie) {
        Movie movie = movieRepository.findById(idMovie)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Film introuvable."));

        UserWatchlistKey key = new UserWatchlistKey(user.getIdUser(), idMovie);
        if (userWatchlistRepository.existsById(key)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ce film est deja dans votre watchlist.");
        }

        UserWatchlist saved = userWatchlistRepository.save(new UserWatchlist(user, movie));
        activityService.recordActivity(user, ActivityType.WATCHLIST_ADDED, movie);
        return saved;
    }

    public void removeFromWatchlist(User user, Integer idMovie) {
        UserWatchlistKey key = new UserWatchlistKey(user.getIdUser(), idMovie);
        if (!userWatchlistRepository.existsById(key)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Ce film n'est pas dans votre watchlist.");
        }
        userWatchlistRepository.deleteById(key);
    }
}
