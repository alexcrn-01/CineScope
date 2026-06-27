package be.cinescope.cinescope_backend.Model.Repositories;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import be.cinescope.cinescope_backend.Model.BL.Review;

public interface ReviewRepository
        extends PagingAndSortingRepository<Review, Integer>, CrudRepository<Review, Integer> {

    Optional<Review> findByUser_IdUserAndMovie_IdMovie(@Param("idUser") Integer idUser,
            @Param("idMovie") Integer idMovie);

    Page<Review> findByMovie_IdMovie(@Param("idMovie") Integer idMovie, Pageable pageable);
}
