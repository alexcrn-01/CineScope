package be.cinescope.cinescope_backend.Model.Repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import be.cinescope.cinescope_backend.Model.IntermediateTable.MovieDirector;
import be.cinescope.cinescope_backend.Model.IntermediateTable.MovieDirectorKey;

@RepositoryRestResource(collectionResourceRel = "movieDirectors", path = "movie-directors")
public interface MovieDirectorRepository
        extends PagingAndSortingRepository<MovieDirector, MovieDirectorKey>, CrudRepository<MovieDirector, MovieDirectorKey> {

    List<MovieDirector> findByMovie_IdMovie(@Param("idMovie") Integer idMovie);

    List<MovieDirector> findByPerson_IdPerson(@Param("idPerson") Integer idPerson);
}
