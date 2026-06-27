package be.cinescope.cinescope_backend.Services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import be.cinescope.cinescope_backend.Model.BL.Activity;
import be.cinescope.cinescope_backend.Model.BL.ActivityType;
import be.cinescope.cinescope_backend.Model.BL.Movie;
import be.cinescope.cinescope_backend.Model.BL.User;
import be.cinescope.cinescope_backend.Model.Repositories.ActivityRepository;
import be.cinescope.cinescope_backend.Model.Repositories.UserFollowRepository;

@Service
public class ActivityService {

    private final ActivityRepository activityRepository;
    private final UserFollowRepository userFollowRepository;

    public ActivityService(ActivityRepository activityRepository, UserFollowRepository userFollowRepository) {
        this.activityRepository = activityRepository;
        this.userFollowRepository = userFollowRepository;
    }

    // Enregistre une action (review, ajout de liste, film vu...) pour alimenter le fil d'activite.
    public void recordActivity(User user, ActivityType type, Movie movie) {
        activityRepository.save(new Activity(user, type, movie));
    }

    public Page<Activity> getFeed(Integer idUser, Pageable pageable) {
        List<Integer> followedIds = userFollowRepository.findByFollower_IdUser(idUser).stream()
                .map(follow -> follow.getFollowed().getIdUser())
                .toList();

        // Pas d'abonnements : le fil est vide plutot que de retourner toutes les activites.
        if (followedIds.isEmpty()) {
            return Page.empty(pageable);
        }

        return activityRepository.findByUser_IdUserInOrderByCreatedAtActivityDesc(followedIds, pageable);
    }
}
