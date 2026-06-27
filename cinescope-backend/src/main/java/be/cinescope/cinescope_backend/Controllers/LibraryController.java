package be.cinescope.cinescope_backend.Controllers;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import be.cinescope.cinescope_backend.Controllers.DTO.FavoriteRequest;
import be.cinescope.cinescope_backend.Controllers.DTO.FavoriteResponse;
import be.cinescope.cinescope_backend.Controllers.DTO.MovieSummaryResponse;
import be.cinescope.cinescope_backend.Controllers.DTO.PageResponse;
import be.cinescope.cinescope_backend.Controllers.DTO.WatchedEntryResponse;
import be.cinescope.cinescope_backend.Controllers.DTO.WatchedRequest;
import be.cinescope.cinescope_backend.Controllers.DTO.WatchlistRequest;
import be.cinescope.cinescope_backend.Services.FavoriteService;
import be.cinescope.cinescope_backend.Services.WatchedService;
import be.cinescope.cinescope_backend.Services.WatchlistService;
import be.cinescope.cinescope_backend.security.CustomUserDetails;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class LibraryController {

    private final WatchlistService watchlistService;
    private final WatchedService watchedService;
    private final FavoriteService favoriteService;

    public LibraryController(WatchlistService watchlistService, WatchedService watchedService,
            FavoriteService favoriteService) {
        this.watchlistService = watchlistService;
        this.watchedService = watchedService;
        this.favoriteService = favoriteService;
    }

    @GetMapping("/watchlist")
    public PageResponse<MovieSummaryResponse> getWatchlist(@AuthenticationPrincipal CustomUserDetails principal,
            @PageableDefault(size = 20) Pageable pageable) {
        return PageResponse.from(watchlistService.getWatchlist(principal.getUser().getIdUser(), pageable)
                .map(entry -> MovieSummaryResponse.from(entry.getMovie())));
    }

    @PostMapping("/watchlist")
    @ResponseStatus(HttpStatus.CREATED)
    public MovieSummaryResponse addToWatchlist(@AuthenticationPrincipal CustomUserDetails principal,
            @Valid @RequestBody WatchlistRequest request) {
        return MovieSummaryResponse.from(
                watchlistService.addToWatchlist(principal.getUser(), request.getIdMovie()).getMovie());
    }

    @DeleteMapping("/watchlist/{movieId}")
    public ResponseEntity<Void> removeFromWatchlist(@AuthenticationPrincipal CustomUserDetails principal,
            @PathVariable Integer movieId) {
        watchlistService.removeFromWatchlist(principal.getUser(), movieId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/watched")
    public PageResponse<WatchedEntryResponse> getWatched(@AuthenticationPrincipal CustomUserDetails principal,
            @PageableDefault(size = 20) Pageable pageable) {
        return PageResponse.from(watchedService.getWatched(principal.getUser().getIdUser(), pageable)
                .map(WatchedEntryResponse::from));
    }

    @PostMapping("/watched")
    public WatchedEntryResponse markAsWatched(@AuthenticationPrincipal CustomUserDetails principal,
            @Valid @RequestBody WatchedRequest request) {
        return WatchedEntryResponse.from(watchedService.markAsWatched(principal.getUser(), request.getIdMovie(),
                request.getWatchedDateUserMovieWatched()));
    }

    @DeleteMapping("/watched/{movieId}")
    public ResponseEntity<Void> removeWatched(@AuthenticationPrincipal CustomUserDetails principal,
            @PathVariable Integer movieId) {
        watchedService.removeWatched(principal.getUser(), movieId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/favorites")
    public List<FavoriteResponse> getMyFavorites(@AuthenticationPrincipal CustomUserDetails principal) {
        return favoriteService.getFavorites(principal.getUser().getIdUser()).stream()
                .map(FavoriteResponse::from)
                .toList();
    }

    @PostMapping("/favorites")
    public FavoriteResponse addFavorite(@AuthenticationPrincipal CustomUserDetails principal,
            @Valid @RequestBody FavoriteRequest request) {
        return FavoriteResponse.from(
                favoriteService.addFavorite(principal.getUser(), request.getIdMovie(), request.getPositionUserFavorite()));
    }

    @DeleteMapping("/favorites/{movieId}")
    public ResponseEntity<Void> removeFavorite(@AuthenticationPrincipal CustomUserDetails principal,
            @PathVariable Integer movieId) {
        favoriteService.removeFavorite(principal.getUser(), movieId);
        return ResponseEntity.noContent().build();
    }
}
