package be.cinescope.cinescope_backend.Controllers;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import be.cinescope.cinescope_backend.Controllers.DTO.AdminUserResponse;
import be.cinescope.cinescope_backend.Controllers.DTO.ImportResultResponse;
import be.cinescope.cinescope_backend.Controllers.DTO.PageResponse;
import be.cinescope.cinescope_backend.Controllers.DTO.ReviewReportResponse;
import be.cinescope.cinescope_backend.Controllers.DTO.UpdateRoleRequest;
import be.cinescope.cinescope_backend.Services.AdminService;
import be.cinescope.cinescope_backend.Services.TmdbImportService;
import be.cinescope.cinescope_backend.security.CustomUserDetails;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final TmdbImportService tmdbImportService;
    private final AdminService adminService;

    public AdminController(TmdbImportService tmdbImportService, AdminService adminService) {
        this.tmdbImportService = tmdbImportService;
        this.adminService = adminService;
    }

    @PostMapping("/movies/import")
    public ImportResultResponse importMovies(
            @RequestParam(defaultValue = "popular") String list,
            @RequestParam(defaultValue = "1") int pages) {
        return tmdbImportService.importMovies(list, pages);
    }

    @GetMapping("/users")
    public PageResponse<AdminUserResponse> getUsers(@PageableDefault(size = 20) Pageable pageable) {
        return PageResponse.from(adminService.getUsers(pageable).map(AdminUserResponse::from));
    }

    @PutMapping("/users/{id}/role")
    public AdminUserResponse updateUserRole(@AuthenticationPrincipal CustomUserDetails principal,
            @PathVariable Integer id, @Valid @RequestBody UpdateRoleRequest request) {
        return AdminUserResponse.from(adminService.updateRole(principal.getUser(), id, request.getRoleUser()));
    }

    @PostMapping("/users/{id}/block")
    public ResponseEntity<Void> blockUser(@AuthenticationPrincipal CustomUserDetails principal,
            @PathVariable Integer id) {
        adminService.setBlocked(principal.getUser(), id, true);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/users/{id}/block")
    public ResponseEntity<Void> unblockUser(@AuthenticationPrincipal CustomUserDetails principal,
            @PathVariable Integer id) {
        adminService.setBlocked(principal.getUser(), id, false);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/reports")
    public PageResponse<ReviewReportResponse> getReports(
            @PageableDefault(size = 20, sort = "createdAtReviewReport", direction = Sort.Direction.DESC) Pageable pageable) {
        return PageResponse.from(adminService.getReports(pageable).map(ReviewReportResponse::from));
    }

    @DeleteMapping("/reports/{idReview}/{idUser}")
    public ResponseEntity<Void> dismissReport(@PathVariable Integer idReview, @PathVariable Integer idUser) {
        adminService.dismissReport(idReview, idUser);
        return ResponseEntity.noContent().build();
    }
}
