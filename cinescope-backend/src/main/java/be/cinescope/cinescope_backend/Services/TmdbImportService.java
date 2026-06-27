package be.cinescope.cinescope_backend.Services;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import be.cinescope.cinescope_backend.Controllers.DTO.ImportResultResponse;
import be.cinescope.cinescope_backend.Model.BL.Genre;
import be.cinescope.cinescope_backend.Model.BL.Movie;
import be.cinescope.cinescope_backend.Model.BL.Person;
import be.cinescope.cinescope_backend.Model.IntermediateTable.MovieCast;
import be.cinescope.cinescope_backend.Model.IntermediateTable.MovieCastKey;
import be.cinescope.cinescope_backend.Model.IntermediateTable.MovieDirector;
import be.cinescope.cinescope_backend.Model.IntermediateTable.MovieDirectorKey;
import be.cinescope.cinescope_backend.Model.IntermediateTable.MovieGenre;
import be.cinescope.cinescope_backend.Model.IntermediateTable.MovieGenreKey;
import be.cinescope.cinescope_backend.Model.Repositories.GenreRepository;
import be.cinescope.cinescope_backend.Model.Repositories.MovieCastRepository;
import be.cinescope.cinescope_backend.Model.Repositories.MovieDirectorRepository;
import be.cinescope.cinescope_backend.Model.Repositories.MovieGenreRepository;
import be.cinescope.cinescope_backend.Model.Repositories.MovieRepository;
import be.cinescope.cinescope_backend.Model.Repositories.PersonRepository;
import be.cinescope.cinescope_backend.Services.Tmdb.TmdbClient;
import be.cinescope.cinescope_backend.Services.Tmdb.Dto.TmdbCastMemberDto;
import be.cinescope.cinescope_backend.Services.Tmdb.Dto.TmdbCreditsDto;
import be.cinescope.cinescope_backend.Services.Tmdb.Dto.TmdbCrewMemberDto;
import be.cinescope.cinescope_backend.Services.Tmdb.Dto.TmdbGenreDto;
import be.cinescope.cinescope_backend.Services.Tmdb.Dto.TmdbGenreListResponse;
import be.cinescope.cinescope_backend.Services.Tmdb.Dto.TmdbMovieDetailDto;
import be.cinescope.cinescope_backend.Services.Tmdb.Dto.TmdbMovieRefDto;

@Service
public class TmdbImportService {

    private static final Set<String> ALLOWED_LISTS = Set.of("popular", "top_rated", "now_playing", "upcoming");
    // Limite le casting au top 10 pour eviter de stocker des centaines de figurants.
    private static final int CAST_LIMIT = 10;

    private final TmdbClient tmdbClient;
    private final MovieRepository movieRepository;
    private final GenreRepository genreRepository;
    private final PersonRepository personRepository;
    private final MovieGenreRepository movieGenreRepository;
    private final MovieDirectorRepository movieDirectorRepository;
    private final MovieCastRepository movieCastRepository;

    public TmdbImportService(TmdbClient tmdbClient, MovieRepository movieRepository, GenreRepository genreRepository,
            PersonRepository personRepository, MovieGenreRepository movieGenreRepository,
            MovieDirectorRepository movieDirectorRepository, MovieCastRepository movieCastRepository) {
        this.tmdbClient = tmdbClient;
        this.movieRepository = movieRepository;
        this.genreRepository = genreRepository;
        this.personRepository = personRepository;
        this.movieGenreRepository = movieGenreRepository;
        this.movieDirectorRepository = movieDirectorRepository;
        this.movieCastRepository = movieCastRepository;
    }

    public ImportResultResponse importMovies(String list, int pages) {
        if (!ALLOWED_LISTS.contains(list)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Liste invalide. Valeurs possibles : " + ALLOWED_LISTS);
        }
        if (pages < 1 || pages > 10) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le nombre de pages doit etre entre 1 et 10.");
        }

        // Les genres sont synchronises en premier pour que les references soient valides lors de l'import des films.
        int genresSynced = syncGenres();

        int created = 0;
        int updated = 0;
        for (int page = 1; page <= pages; page++) {
            List<TmdbMovieRefDto> results = tmdbClient.fetchMovieList(list, page).getResults();
            if (results == null) {
                continue;
            }
            for (TmdbMovieRefDto ref : results) {
                TmdbMovieDetailDto detail = tmdbClient.fetchMovieDetail(ref.getId());
                if (upsertMovie(detail)) {
                    created++;
                } else {
                    updated++;
                }
            }
        }

        return new ImportResultResponse(genresSynced, created, updated);
    }

    // Cree ou met a jour les genres en base depuis la liste TMDB. Retourne le nombre de genres traites.
    private int syncGenres() {
        TmdbGenreListResponse response = tmdbClient.fetchGenres();
        if (response.getGenres() == null) {
            return 0;
        }
        int count = 0;
        for (TmdbGenreDto dto : response.getGenres()) {
            Genre genre = genreRepository.findByTmdbIdGenre(dto.getId());
            if (genre == null) {
                genre = new Genre();
                genre.setTmdbIdGenre(dto.getId());
            }
            genre.setNameGenre(dto.getName());
            genreRepository.save(genre);
            count++;
        }
        return count;
    }

    // Cree le film s'il n'existe pas encore, le met a jour sinon. Retourne true si creation.
    private boolean upsertMovie(TmdbMovieDetailDto detail) {
        Movie movie = movieRepository.findByTmdbIdMovie(detail.getId());
        boolean isNew = movie == null;
        if (isNew) {
            movie = new Movie();
            movie.setTmdbIdMovie(detail.getId());
        }
        movie.setTitleMovie(detail.getTitle());
        movie.setOriginalTitleMovie(detail.getOriginalTitle());
        movie.setOverviewMovie(detail.getOverview());
        movie.setRuntimeMovie(detail.getRuntime());
        movie.setPosterPathMovie(detail.getPosterPath());
        movie.setAverageRatingMovie(detail.getVoteAverage());
        movie.setVoteCountMovie(detail.getVoteCount());
        movie.setReleaseDateMovie(parseDate(detail.getReleaseDate()));
        movie = movieRepository.save(movie);

        linkGenres(movie, detail.getGenres());
        linkDirectors(movie, detail.getCredits());
        linkCast(movie, detail.getCredits());

        return isNew;
    }

    private LocalDate parseDate(String releaseDate) {
        if (releaseDate == null || releaseDate.isBlank()) {
            return null;
        }
        return LocalDate.parse(releaseDate);
    }

    // Ne cree le lien que si le genre existe deja en base (normalement syncronise avant l'import).
    private void linkGenres(Movie movie, List<TmdbGenreDto> genres) {
        if (genres == null) {
            return;
        }
        for (TmdbGenreDto dto : genres) {
            Genre genre = genreRepository.findByTmdbIdGenre(dto.getId());
            if (genre == null) {
                continue;
            }
            MovieGenreKey key = new MovieGenreKey(movie.getIdMovie(), genre.getIdGenre());
            if (!movieGenreRepository.existsById(key)) {
                movieGenreRepository.save(new MovieGenre(movie, genre));
            }
        }
    }

    // Filtre les membres de l'equipe technique pour ne garder que les realisateurs.
    private void linkDirectors(Movie movie, TmdbCreditsDto credits) {
        if (credits == null || credits.getCrew() == null) {
            return;
        }
        for (TmdbCrewMemberDto dto : credits.getCrew()) {
            if (!"Director".equals(dto.getJob())) {
                continue;
            }
            Person person = upsertPerson(dto.getId(), dto.getName(), dto.getProfilePath());
            MovieDirectorKey key = new MovieDirectorKey(movie.getIdMovie(), person.getIdPerson());
            if (!movieDirectorRepository.existsById(key)) {
                movieDirectorRepository.save(new MovieDirector(movie, person));
            }
        }
    }

    // Trie par ordre d'affichage TMDB et limite au CAST_LIMIT premiers acteurs.
    private void linkCast(Movie movie, TmdbCreditsDto credits) {
        if (credits == null || credits.getCast() == null) {
            return;
        }
        credits.getCast().stream()
                .sorted(Comparator.comparing(TmdbCastMemberDto::getOrder,
                        Comparator.nullsLast(Comparator.naturalOrder())))
                .limit(CAST_LIMIT)
                .forEach(dto -> {
                    Person person = upsertPerson(dto.getId(), dto.getName(), dto.getProfilePath());
                    MovieCastKey key = new MovieCastKey(movie.getIdMovie(), person.getIdPerson());
                    if (!movieCastRepository.existsById(key)) {
                        movieCastRepository.save(new MovieCast(movie, person));
                    }
                });
    }

    // Cree ou met a jour une personne (acteur / realisateur) identifiee par son ID TMDB.
    private Person upsertPerson(Integer tmdbId, String name, String profilePath) {
        Person person = personRepository.findByTmdbIdPerson(tmdbId);
        if (person == null) {
            person = new Person();
            person.setTmdbIdPerson(tmdbId);
        }
        person.setNamePerson(name);
        person.setProfilePathPerson(profilePath);
        return personRepository.save(person);
    }
}
