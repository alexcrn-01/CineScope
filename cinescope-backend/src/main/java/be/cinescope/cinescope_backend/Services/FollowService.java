package be.cinescope.cinescope_backend.Services;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import be.cinescope.cinescope_backend.Model.BL.User;
import be.cinescope.cinescope_backend.Model.IntermediateTable.UserFollow;
import be.cinescope.cinescope_backend.Model.IntermediateTable.UserFollowKey;
import be.cinescope.cinescope_backend.Model.Repositories.UserFollowRepository;
import be.cinescope.cinescope_backend.Model.Repositories.UserRepository;

@Service
public class FollowService {

    private final UserRepository userRepository;
    private final UserFollowRepository userFollowRepository;

    public FollowService(UserRepository userRepository, UserFollowRepository userFollowRepository) {
        this.userRepository = userRepository;
        this.userFollowRepository = userFollowRepository;
    }

    public void follow(User follower, Integer idFollowed) {
        if (follower.getIdUser().equals(idFollowed)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Vous ne pouvez pas vous suivre vous-meme.");
        }

        User followed = userRepository.findById(idFollowed)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Utilisateur introuvable."));

        UserFollowKey key = new UserFollowKey(follower.getIdUser(), idFollowed);
        if (userFollowRepository.existsById(key)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Vous suivez deja cet utilisateur.");
        }

        userFollowRepository.save(new UserFollow(follower, followed));
    }

    public void unfollow(User follower, Integer idFollowed) {
        UserFollowKey key = new UserFollowKey(follower.getIdUser(), idFollowed);

        if (!userFollowRepository.existsById(key)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Vous ne suivez pas cet utilisateur.");
        }

        userFollowRepository.deleteById(key);
    }
}
