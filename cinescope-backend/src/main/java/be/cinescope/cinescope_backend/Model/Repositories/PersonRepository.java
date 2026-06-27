package be.cinescope.cinescope_backend.Model.Repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import be.cinescope.cinescope_backend.Model.BL.Person;

@RepositoryRestResource(collectionResourceRel = "persons", path = "persons")
public interface PersonRepository extends PagingAndSortingRepository<Person, Integer>, CrudRepository<Person, Integer> {

    List<Person> findByNamePerson(@Param("namePerson") String namePerson);

    Person findByTmdbIdPerson(@Param("tmdbIdPerson") Integer tmdbIdPerson);
}
