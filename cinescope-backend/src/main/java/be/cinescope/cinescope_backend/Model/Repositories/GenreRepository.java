package be.cinescope.cinescope_backend.Model.Repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import be.cinescope.cinescope_backend.Model.BL.Genre;

@RepositoryRestResource(collectionResourceRel = "genres", path = "genres")
public interface GenreRepository extends PagingAndSortingRepository<Genre, Integer>, CrudRepository<Genre, Integer> {

    Genre findByNameGenre(@Param("nameGenre") String nameGenre);

    Genre findByTmdbIdGenre(@Param("tmdbIdGenre") Integer tmdbIdGenre);
}
