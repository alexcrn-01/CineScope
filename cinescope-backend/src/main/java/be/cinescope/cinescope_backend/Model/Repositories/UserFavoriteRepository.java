package be.cinescope.cinescope_backend.Model.Repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import be.cinescope.cinescope_backend.Model.IntermediateTable.UserFavorite;
import be.cinescope.cinescope_backend.Model.IntermediateTable.UserFavoriteKey;

@RepositoryRestResource(collectionResourceRel = "favorites", path = "favorites")
public interface UserFavoriteRepository
        extends PagingAndSortingRepository<UserFavorite, UserFavoriteKey>, CrudRepository<UserFavorite, UserFavoriteKey> {

    List<UserFavorite> findByUser_IdUser(@Param("idUser") Integer idUser);

    List<UserFavorite> findByUser_IdUserOrderByPositionUserFavoriteAsc(@Param("idUser") Integer idUser);

    List<UserFavorite> findByMovie_IdMovie(@Param("idMovie") Integer idMovie);

    long countByUser_IdUser(@Param("idUser") Integer idUser);
}
