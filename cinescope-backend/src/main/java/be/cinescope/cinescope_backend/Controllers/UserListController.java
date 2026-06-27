package be.cinescope.cinescope_backend.Controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import be.cinescope.cinescope_backend.Controllers.DTO.AddMovieToListRequest;
import be.cinescope.cinescope_backend.Controllers.DTO.CreateListRequest;
import be.cinescope.cinescope_backend.Controllers.DTO.RenameListRequest;
import be.cinescope.cinescope_backend.Controllers.DTO.UserListDetailResponse;
import be.cinescope.cinescope_backend.Controllers.DTO.UserListSummaryResponse;
import be.cinescope.cinescope_backend.Services.UserListService;
import be.cinescope.cinescope_backend.security.CustomUserDetails;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/lists")
public class UserListController {

    private final UserListService userListService;

    public UserListController(UserListService userListService) {
        this.userListService = userListService;
    }

    @GetMapping
    public List<UserListSummaryResponse> getMyLists(@AuthenticationPrincipal CustomUserDetails principal) {
        return userListService.getLists(principal.getUser().getIdUser()).stream()
                .map(UserListSummaryResponse::from)
                .toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserListSummaryResponse createList(@AuthenticationPrincipal CustomUserDetails principal,
            @Valid @RequestBody CreateListRequest request) {
        return UserListSummaryResponse.from(userListService.createList(principal.getUser(), request.getNameList()));
    }

    @GetMapping("/{id}")
    public UserListDetailResponse getList(@AuthenticationPrincipal CustomUserDetails principal,
            @PathVariable Integer id) {
        return UserListDetailResponse.from(userListService.getOwnedList(principal.getUser(), id));
    }

    @PutMapping("/{id}")
    public UserListSummaryResponse renameList(@AuthenticationPrincipal CustomUserDetails principal,
            @PathVariable Integer id, @Valid @RequestBody RenameListRequest request) {
        return UserListSummaryResponse.from(userListService.renameList(principal.getUser(), id, request.getNameList()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteList(@AuthenticationPrincipal CustomUserDetails principal,
            @PathVariable Integer id) {
        userListService.deleteList(principal.getUser(), id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/movies")
    public UserListDetailResponse addMovie(@AuthenticationPrincipal CustomUserDetails principal,
            @PathVariable Integer id, @Valid @RequestBody AddMovieToListRequest request) {
        return UserListDetailResponse.from(userListService.addMovie(principal.getUser(), id, request.getIdMovie()));
    }

    @DeleteMapping("/{id}/movies/{movieId}")
    public ResponseEntity<Void> removeMovie(@AuthenticationPrincipal CustomUserDetails principal,
            @PathVariable Integer id, @PathVariable Integer movieId) {
        userListService.removeMovie(principal.getUser(), id, movieId);
        return ResponseEntity.noContent().build();
    }
}
