package be.cinescope.cinescope_backend.Model.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import be.cinescope.cinescope_backend.Model.BL.Movie;

@RepositoryRestResource(collectionResourceRel = "movies", path = "movies")
public interface MovieRepository extends PagingAndSortingRepository<Movie, Integer>, CrudRepository<Movie, Integer>,
        JpaSpecificationExecutor<Movie> {

    List<Movie> findByTitleMovie(@Param("titleMovie") String titleMovie);

    Movie findByTmdbIdMovie(@Param("tmdbIdMovie") Integer tmdbIdMovie);
}
