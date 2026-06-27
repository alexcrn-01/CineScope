package be.cinescope.cinescope_backend.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import be.cinescope.cinescope_backend.Controllers.DTO.GenreStatResponse;
import be.cinescope.cinescope_backend.Controllers.DTO.UserStatsResponse;
import be.cinescope.cinescope_backend.Model.BL.Genre;
import be.cinescope.cinescope_backend.Model.Repositories.MovieGenreRepository;
import be.cinescope.cinescope_backend.Model.Repositories.UserMovieWatchedRepository;

@Service
public class StatsService {

    // Affiche les 5 genres les plus frequents dans les films vus par l'utilisateur.
    private static final int FAVORITE_GENRES_LIMIT = 5;

    private final UserMovieWatchedRepository userMovieWatchedRepository;
    private final MovieGenreRepository movieGenreRepository;

    public StatsService(UserMovieWatchedRepository userMovieWatchedRepository, MovieGenreRepository movieGenreRepository) {
        this.userMovieWatchedRepository = userMovieWatchedRepository;
        this.movieGenreRepository = movieGenreRepository;
    }

    public UserStatsResponse getUserStats(Integer idUser) {
        long watchedMoviesCount = userMovieWatchedRepository.countByUser_IdUser(idUser);
        long totalWatchTimeMinutes = userMovieWatchedRepository.sumRuntimeMinutesByUser(idUser);

        // La requete personnalisee retourne des Object[] : [Genre, count]. Le cast est necessaire ici.
        List<GenreStatResponse> favoriteGenres = movieGenreRepository.findGenreStatsForWatchedMovies(idUser).stream()
                .limit(FAVORITE_GENRES_LIMIT)
                .map(row -> GenreStatResponse.of((Genre) row[0], (Long) row[1]))
                .toList();

        return UserStatsResponse.of(idUser, watchedMoviesCount, totalWatchTimeMinutes, favoriteGenres);
    }
}
