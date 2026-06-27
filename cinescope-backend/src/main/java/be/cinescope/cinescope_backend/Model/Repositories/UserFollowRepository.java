package be.cinescope.cinescope_backend.Model.Repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import be.cinescope.cinescope_backend.Model.IntermediateTable.UserFollow;
import be.cinescope.cinescope_backend.Model.IntermediateTable.UserFollowKey;

@RepositoryRestResource(collectionResourceRel = "follows", path = "follows")
public interface UserFollowRepository
        extends PagingAndSortingRepository<UserFollow, UserFollowKey>, CrudRepository<UserFollow, UserFollowKey> {

    List<UserFollow> findByFollower_IdUser(@Param("idUser") Integer idUser);

    List<UserFollow> findByFollowed_IdUser(@Param("idUser") Integer idUser);
}
