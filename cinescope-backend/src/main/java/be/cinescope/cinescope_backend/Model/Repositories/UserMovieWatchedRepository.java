package be.cinescope.cinescope_backend.Model.Repositories;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import be.cinescope.cinescope_backend.Model.IntermediateTable.UserMovieWatched;
import be.cinescope.cinescope_backend.Model.IntermediateTable.UserMovieWatchedKey;

@RepositoryRestResource(collectionResourceRel = "watched", path = "watched")
public interface UserMovieWatchedRepository
        extends PagingAndSortingRepository<UserMovieWatched, UserMovieWatchedKey>, CrudRepository<UserMovieWatched, UserMovieWatchedKey> {

    List<UserMovieWatched> findByUser_IdUser(@Param("idUser") Integer idUser);

    Page<UserMovieWatched> findByUser_IdUser(@Param("idUser") Integer idUser, Pageable pageable);

    List<UserMovieWatched> findByMovie_IdMovie(@Param("idMovie") Integer idMovie);

    long countByUser_IdUser(@Param("idUser") Integer idUser);

    @Query("SELECT COALESCE(SUM(umw.movie.runtimeMovie), 0) FROM UserMovieWatched umw WHERE umw.user.idUser = :idUser")
    Long sumRuntimeMinutesByUser(@Param("idUser") Integer idUser);
}
