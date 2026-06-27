package be.cinescope.cinescope_backend.Model.Repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import be.cinescope.cinescope_backend.Model.IntermediateTable.ReviewLike;
import be.cinescope.cinescope_backend.Model.IntermediateTable.ReviewLikeKey;

public interface ReviewLikeRepository extends CrudRepository<ReviewLike, ReviewLikeKey> {

    long countByReview_IdReview(@Param("idReview") Integer idReview);
}
