package be.cinescope.cinescope_backend.Controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import be.cinescope.cinescope_backend.Controllers.DTO.ChangePasswordRequest;
import be.cinescope.cinescope_backend.Controllers.DTO.FavoriteResponse;
import be.cinescope.cinescope_backend.Controllers.DTO.PatternRequest;
import be.cinescope.cinescope_backend.Controllers.DTO.PublicUserProfileResponse;
import be.cinescope.cinescope_backend.Controllers.DTO.UpdateProfileRequest;
import be.cinescope.cinescope_backend.Controllers.DTO.UserListSummaryResponse;
import be.cinescope.cinescope_backend.Controllers.DTO.UserProfileResponse;
import be.cinescope.cinescope_backend.Controllers.DTO.UserStatsResponse;
import be.cinescope.cinescope_backend.Model.BL.User;
import be.cinescope.cinescope_backend.Services.FavoriteService;
import be.cinescope.cinescope_backend.Services.FollowService;
import be.cinescope.cinescope_backend.Services.StatsService;
import be.cinescope.cinescope_backend.Services.UserListService;
import be.cinescope.cinescope_backend.Services.UserService;
import be.cinescope.cinescope_backend.security.CustomUserDetails;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final FollowService followService;
    private final FavoriteService favoriteService;
    private final StatsService statsService;
    private final UserListService userListService;

    public UserController(UserService userService, FollowService followService, FavoriteService favoriteService,
            StatsService statsService, UserListService userListService) {
        this.userService = userService;
        this.followService = followService;
        this.favoriteService = favoriteService;
        this.statsService = statsService;
        this.userListService = userListService;
    }

    // @AuthenticationPrincipal injecte l'utilisateur connecte depuis le contexte de securite Spring.
    @GetMapping("/me")
    public UserProfileResponse getMyProfile(@AuthenticationPrincipal CustomUserDetails principal) {
        return UserProfileResponse.from(principal.getUser(), getFavorites(principal.getUser().getIdUser()));
    }

    @PutMapping("/me")
    public UserProfileResponse updateMyProfile(@AuthenticationPrincipal CustomUserDetails principal,
            @Valid @RequestBody UpdateProfileRequest request) {
        User updated = userService.updateProfile(principal.getUser(), request.getUsernameUser(), request.getEmailUser());
        return UserProfileResponse.from(updated, getFavorites(updated.getIdUser()));
    }

    @PutMapping("/me/password")
    public ResponseEntity<Void> changeMyPassword(@AuthenticationPrincipal CustomUserDetails principal,
            @Valid @RequestBody ChangePasswordRequest request) {
        userService.changePassword(principal.getUser(), request.getCurrentPasswordUser(), request.getNewPasswordUser());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public PublicUserProfileResponse getPublicProfile(@PathVariable Integer id) {
        User user = userService.getById(id);
        return PublicUserProfileResponse.from(user, getFavorites(user.getIdUser()));
    }

    // getById verifie que l'utilisateur existe avant de calculer ses statistiques.
    @GetMapping("/{id}/stats")
    public UserStatsResponse getUserStats(@PathVariable Integer id) {
        userService.getById(id);
        return statsService.getUserStats(id);
    }

    // Les favoris sont inclus dans la reponse profil : methode privee pour eviter la duplication.
    private List<FavoriteResponse> getFavorites(Integer idUser) {
        return favoriteService.getFavorites(idUser).stream()
                .map(FavoriteResponse::from)
                .toList();
    }

    @GetMapping("/{id}/lists")
    public List<UserListSummaryResponse> getPublicLists(@PathVariable Integer id) {
        return userListService.getLists(id).stream()
                .map(UserListSummaryResponse::from)
                .toList();
    }

    @PostMapping("/me/pattern")
    public ResponseEntity<Void> setPattern(@AuthenticationPrincipal CustomUserDetails principal,
            @Valid @RequestBody PatternRequest request) {
        userService.setPattern(principal.getUser(), request.getPattern());
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/me/pattern")
    public ResponseEntity<Void> removePattern(@AuthenticationPrincipal CustomUserDetails principal) {
        userService.removePattern(principal.getUser());
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/follow")
    public ResponseEntity<Void> followUser(@AuthenticationPrincipal CustomUserDetails principal, @PathVariable Integer id) {
        followService.follow(principal.getUser(), id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}/follow")
    public ResponseEntity<Void> unfollowUser(@AuthenticationPrincipal CustomUserDetails principal, @PathVariable Integer id) {
        followService.unfollow(principal.getUser(), id);
        return ResponseEntity.noContent().build();
    }
}
