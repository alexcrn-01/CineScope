package be.cinescope.cinescope_backend.Services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import be.cinescope.cinescope_backend.Model.BL.ActivityType;
import be.cinescope.cinescope_backend.Model.BL.Movie;
import be.cinescope.cinescope_backend.Model.BL.User;
import be.cinescope.cinescope_backend.Model.BL.UserList;
import be.cinescope.cinescope_backend.Model.IntermediateTable.UserListMovie;
import be.cinescope.cinescope_backend.Model.Repositories.MovieRepository;
import be.cinescope.cinescope_backend.Model.Repositories.UserListRepository;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserListService {

    private final UserListRepository userListRepository;
    private final MovieRepository movieRepository;
    private final ActivityService activityService;

    public UserListService(UserListRepository userListRepository, MovieRepository movieRepository,
            ActivityService activityService) {
        this.userListRepository = userListRepository;
        this.movieRepository = movieRepository;
        this.activityService = activityService;
    }

    public UserList createList(User user, String nameList) {
        return userListRepository.save(new UserList(user, nameList));
    }

    public List<UserList> getLists(Integer idUser) {
        return userListRepository.findByUser_IdUserOrderByCreatedAtListDesc(idUser);
    }

    // Recupere la liste uniquement si elle appartient a l'utilisateur — 404 sinon (pas de 403 pour ne pas reveler l'existence).
    public UserList getOwnedList(User user, Integer idList) {
        return userListRepository.findByIdListAndUser_IdUser(idList, user.getIdUser())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Liste introuvable."));
    }

    public UserList getPublicList(Integer idList) {
        return userListRepository.findById(idList)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Liste introuvable."));
    }

    public UserList renameList(User user, Integer idList, String nameList) {
        UserList list = getOwnedList(user, idList);
        list.setNameList(nameList);
        return userListRepository.save(list);
    }

    public void deleteList(User user, Integer idList) {
        UserList list = getOwnedList(user, idList);
        userListRepository.delete(list);
    }

    public UserList addMovie(User user, Integer idList, Integer idMovie) {
        UserList list = getOwnedList(user, idList);

        Movie movie = movieRepository.findById(idMovie)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Film introuvable."));

        boolean alreadyPresent = list.getMovies().stream()
                .anyMatch(m -> m.getMovie().getIdMovie().equals(idMovie));
        if (alreadyPresent) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ce film est deja dans la liste.");
        }

        list.getMovies().add(new UserListMovie(list, movie));
        UserList saved = userListRepository.save(list);

        activityService.recordActivity(user, ActivityType.LIST_MOVIE_ADDED, movie);

        return saved;
    }

    public void removeMovie(User user, Integer idList, Integer idMovie) {
        UserList list = getOwnedList(user, idList);

        // removeIf retourne false si aucun element ne correspond.
        boolean removed = list.getMovies().removeIf(m -> m.getMovie().getIdMovie().equals(idMovie));
        if (!removed) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Ce film ne figure pas dans la liste.");
        }

        userListRepository.save(list);
    }
}
