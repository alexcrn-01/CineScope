package be.cinescope.cinescope_backend.Model.Repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import be.cinescope.cinescope_backend.Model.BL.UserList;

public interface UserListRepository extends JpaRepository<UserList, Integer> {

    List<UserList> findByUser_IdUserOrderByCreatedAtListDesc(Integer idUser);

    Optional<UserList> findByIdListAndUser_IdUser(Integer idList, Integer idUser);
}
