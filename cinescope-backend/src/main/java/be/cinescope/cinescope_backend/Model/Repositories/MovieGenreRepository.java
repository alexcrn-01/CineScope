package be.cinescope.cinescope_backend.Model.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import be.cinescope.cinescope_backend.Model.IntermediateTable.MovieGenre;
import be.cinescope.cinescope_backend.Model.IntermediateTable.MovieGenreKey;

@RepositoryRestResource(collectionResourceRel = "movieGenres", path = "movie-genres")
public interface MovieGenreRepository
        extends PagingAndSortingRepository<MovieGenre, MovieGenreKey>, CrudRepository<MovieGenre, MovieGenreKey> {

    List<MovieGenre> findByMovie_IdMovie(@Param("idMovie") Integer idMovie);

    List<MovieGenre> findByGenre_IdGenre(@Param("idGenre") Integer idGenre);

    @Query("SELECT mg.genre, COUNT(mg) FROM MovieGenre mg "
            + "WHERE mg.movie.idMovie IN (SELECT umw.movie.idMovie FROM UserMovieWatched umw WHERE umw.user.idUser = :idUser) "
            + "GROUP BY mg.genre ORDER BY COUNT(mg) DESC")
    List<Object[]> findGenreStatsForWatchedMovies(@Param("idUser") Integer idUser);
}
