package be.cinescope.cinescope_backend.Model.Repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import be.cinescope.cinescope_backend.Model.IntermediateTable.MovieCast;
import be.cinescope.cinescope_backend.Model.IntermediateTable.MovieCastKey;

@RepositoryRestResource(collectionResourceRel = "movieCast", path = "movie-cast")
public interface MovieCastRepository
        extends PagingAndSortingRepository<MovieCast, MovieCastKey>, CrudRepository<MovieCast, MovieCastKey> {

    List<MovieCast> findByMovie_IdMovie(@Param("idMovie") Integer idMovie);

    List<MovieCast> findByPerson_IdPerson(@Param("idPerson") Integer idPerson);
}
