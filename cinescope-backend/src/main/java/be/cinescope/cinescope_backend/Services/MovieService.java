package be.cinescope.cinescope_backend.Services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import be.cinescope.cinescope_backend.Controllers.DTO.GenreResponse;
import be.cinescope.cinescope_backend.Controllers.DTO.MovieDetailResponse;
import be.cinescope.cinescope_backend.Controllers.DTO.PersonResponse;
import be.cinescope.cinescope_backend.Model.BL.Movie;
import be.cinescope.cinescope_backend.Model.Repositories.MovieCastRepository;
import be.cinescope.cinescope_backend.Model.Repositories.MovieDirectorRepository;
import be.cinescope.cinescope_backend.Model.Repositories.MovieGenreRepository;
import be.cinescope.cinescope_backend.Model.Repositories.MovieRepository;

@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final MovieGenreRepository movieGenreRepository;
    private final MovieDirectorRepository movieDirectorRepository;
    private final MovieCastRepository movieCastRepository;

    public MovieService(MovieRepository movieRepository, MovieGenreRepository movieGenreRepository,
            MovieDirectorRepository movieDirectorRepository, MovieCastRepository movieCastRepository) {
        this.movieRepository = movieRepository;
        this.movieGenreRepository = movieGenreRepository;
        this.movieDirectorRepository = movieDirectorRepository;
        this.movieCastRepository = movieCastRepository;
    }

    // Construit dynamiquement la requete selon les filtres fournis. Les filtres absents sont ignores.
    public Page<Movie> search(String search, Integer genreId, Integer year, Pageable pageable) {
        List<Specification<Movie>> specs = new ArrayList<>();

        if (search != null && !search.isBlank()) {
            specs.add(MovieSpecifications.titleContains(search));
        }
        if (genreId != null) {
            specs.add(MovieSpecifications.hasGenre(genreId));
        }
        if (year != null) {
            specs.add(MovieSpecifications.releasedInYear(year));
        }

        // Specification.allOf() sans criteres retourne tous les films (pas de WHERE).
        return movieRepository.findAll(Specification.allOf(specs), pageable);
    }

    // Charge le film puis ses genres, realisateurs et acteurs en trois requetes separees.
    public MovieDetailResponse getDetail(Integer idMovie) {
        Movie movie = movieRepository.findById(idMovie)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Film introuvable."));

        var genres = movieGenreRepository.findByMovie_IdMovie(idMovie).stream()
                .map(movieGenre -> GenreResponse.from(movieGenre.getGenre()))
                .toList();

        var directors = movieDirectorRepository.findByMovie_IdMovie(idMovie).stream()
                .map(movieDirector -> PersonResponse.from(movieDirector.getPerson()))
                .toList();

        var cast = movieCastRepository.findByMovie_IdMovie(idMovie).stream()
                .map(movieCast -> PersonResponse.from(movieCast.getPerson()))
                .toList();

        return MovieDetailResponse.from(movie, genres, directors, cast);
    }
}
