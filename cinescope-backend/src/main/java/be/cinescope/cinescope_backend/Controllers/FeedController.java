package be.cinescope.cinescope_backend.Controllers;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import be.cinescope.cinescope_backend.Controllers.DTO.ActivityResponse;
import be.cinescope.cinescope_backend.Controllers.DTO.PageResponse;
import be.cinescope.cinescope_backend.Services.ActivityService;
import be.cinescope.cinescope_backend.security.CustomUserDetails;

@RestController
@RequestMapping("/api")
public class FeedController {

    private final ActivityService activityService;

    public FeedController(ActivityService activityService) {
        this.activityService = activityService;
    }

    @GetMapping("/feed")
    public PageResponse<ActivityResponse> getFeed(@AuthenticationPrincipal CustomUserDetails principal,
            @PageableDefault(size = 20) Pageable pageable) {
        return PageResponse.from(activityService.getFeed(principal.getUser().getIdUser(), pageable)
                .map(ActivityResponse::from));
    }
}
