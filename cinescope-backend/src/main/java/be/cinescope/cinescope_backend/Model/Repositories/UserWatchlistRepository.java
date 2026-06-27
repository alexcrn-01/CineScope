package be.cinescope.cinescope_backend.Model.Repositories;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import be.cinescope.cinescope_backend.Model.IntermediateTable.UserWatchlist;
import be.cinescope.cinescope_backend.Model.IntermediateTable.UserWatchlistKey;

@RepositoryRestResource(collectionResourceRel = "watchlist", path = "watchlist")
public interface UserWatchlistRepository
        extends PagingAndSortingRepository<UserWatchlist, UserWatchlistKey>, CrudRepository<UserWatchlist, UserWatchlistKey> {

    List<UserWatchlist> findByUser_IdUser(@Param("idUser") Integer idUser);

    Page<UserWatchlist> findByUser_IdUser(@Param("idUser") Integer idUser, Pageable pageable);

    List<UserWatchlist> findByMovie_IdMovie(@Param("idMovie") Integer idMovie);
}
