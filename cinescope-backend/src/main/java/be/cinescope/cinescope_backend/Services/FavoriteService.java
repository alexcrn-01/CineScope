package be.cinescope.cinescope_backend.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import be.cinescope.cinescope_backend.Model.BL.ActivityType;
import be.cinescope.cinescope_backend.Model.BL.Movie;
import be.cinescope.cinescope_backend.Model.BL.User;
import be.cinescope.cinescope_backend.Model.IntermediateTable.UserFavorite;
import be.cinescope.cinescope_backend.Model.IntermediateTable.UserFavoriteKey;
import be.cinescope.cinescope_backend.Model.Repositories.MovieRepository;
import be.cinescope.cinescope_backend.Model.Repositories.UserFavoriteRepository;

@Service
public class FavoriteService {

    private static final int MAX_FAVORITES = 4;

    private final UserFavoriteRepository userFavoriteRepository;
    private final MovieRepository movieRepository;
    private final ActivityService activityService;

    public FavoriteService(UserFavoriteRepository userFavoriteRepository, MovieRepository movieRepository,
            ActivityService activityService) {
        this.userFavoriteRepository = userFavoriteRepository;
        this.movieRepository = movieRepository;
        this.activityService = activityService;
    }

    public List<UserFavorite> getFavorites(Integer idUser) {
        return userFavoriteRepository.findByUser_IdUserOrderByPositionUserFavoriteAsc(idUser);
    }

    public UserFavorite addFavorite(User user, Integer idMovie, Integer requestedPosition) {
        Movie movie = movieRepository.findById(idMovie)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Film introuvable."));

        UserFavoriteKey key = new UserFavoriteKey(user.getIdUser(), idMovie);
        Optional<UserFavorite> existing = userFavoriteRepository.findById(key);

        List<UserFavorite> currentFavorites = userFavoriteRepository.findByUser_IdUserOrderByPositionUserFavoriteAsc(user.getIdUser());

        int targetPosition;
        if (requestedPosition != null) {
            targetPosition = requestedPosition;
            currentFavorites.stream()
                    .filter(f -> targetPosition == f.getPositionUserFavorite()
                            && !f.getMovie().getIdMovie().equals(idMovie))
                    .findFirst()
                    .ifPresent(userFavoriteRepository::delete);
        } else if (existing.isPresent()) {
            targetPosition = existing.get().getPositionUserFavorite();
        } else {
            targetPosition = nextFreePosition(currentFavorites);
        }

        boolean isNewFavorite = existing.isEmpty();
        UserFavorite favorite = existing.orElseGet(() -> new UserFavorite(user, movie, targetPosition));
        favorite.setPositionUserFavorite(targetPosition);
        UserFavorite saved = userFavoriteRepository.save(favorite);

        if (isNewFavorite) {
            activityService.recordActivity(user, ActivityType.FAVORITE_ADDED, movie);
        }

        return saved;
    }

    public void removeFavorite(User user, Integer idMovie) {
        UserFavoriteKey key = new UserFavoriteKey(user.getIdUser(), idMovie);
        if (!userFavoriteRepository.existsById(key)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Ce film n'est pas dans vos favoris.");
        }
        userFavoriteRepository.deleteById(key);
    }

    private int nextFreePosition(List<UserFavorite> currentFavorites) {
        for (int position = 1; position <= MAX_FAVORITES; position++) {
            final int p = position;
            boolean taken = currentFavorites.stream().anyMatch(f -> p == f.getPositionUserFavorite());
            if (!taken) {
                return p;
            }
        }
        throw new ResponseStatusException(HttpStatus.CONFLICT,
                "Vous avez deja 4 films favoris. Precisez une position a remplacer.");
    }
}
