package be.cinescope.cinescope_backend.Model.Repositories;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import be.cinescope.cinescope_backend.Model.BL.Activity;

public interface ActivityRepository extends PagingAndSortingRepository<Activity, Integer>, CrudRepository<Activity, Integer> {

    Page<Activity> findByUser_IdUserInOrderByCreatedAtActivityDesc(@Param("idUsers") List<Integer> idUsers, Pageable pageable);
}
