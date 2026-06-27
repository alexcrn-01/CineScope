package be.cinescope.cinescope_backend.Services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import be.cinescope.cinescope_backend.Model.BL.User;
import be.cinescope.cinescope_backend.Model.IntermediateTable.ReviewReport;
import be.cinescope.cinescope_backend.Model.IntermediateTable.ReviewReportKey;
import be.cinescope.cinescope_backend.Model.Repositories.ReviewReportRepository;
import be.cinescope.cinescope_backend.Model.Repositories.UserRepository;

@Service
public class AdminService {

    // Roles valides en dur : utiliser un enum rendrait le DTO plus complexe sans gain reel.
    private static final List<String> VALID_ROLES = List.of("USER", "ADMIN");

    private final UserRepository userRepository;
    private final ReviewReportRepository reviewReportRepository;

    public AdminService(UserRepository userRepository, ReviewReportRepository reviewReportRepository) {
        this.userRepository = userRepository;
        this.reviewReportRepository = reviewReportRepository;
    }

    public Page<User> getUsers(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

    // Un admin ne peut pas modifier son propre role pour eviter une auto-degradation accidentelle.
    public User updateRole(User actingAdmin, Integer idUser, String roleUser) {
        if (!VALID_ROLES.contains(roleUser)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Role invalide.");
        }

        User user = userRepository.findById(idUser)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Utilisateur introuvable."));

        if (user.getIdUser().equals(actingAdmin.getIdUser())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Vous ne pouvez pas modifier votre propre role.");
        }

        user.setRoleUser(roleUser);
        return userRepository.save(user);
    }

    // Un admin ne peut pas se bloquer lui-meme, ce qui rendrait le panneau d'admin inaccessible.
    public User setBlocked(User actingAdmin, Integer idUser, boolean blocked) {
        User user = userRepository.findById(idUser)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Utilisateur introuvable."));

        if (user.getIdUser().equals(actingAdmin.getIdUser())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Vous ne pouvez pas vous bloquer vous-meme.");
        }

        // enabled_user = false bloque le compte : le JWT existant est rejete par JwtFilter.
        user.setEnabledUser(!blocked);
        return userRepository.save(user);
    }

    public Page<ReviewReport> getReports(Pageable pageable) {
        return reviewReportRepository.findAll(pageable);
    }

    public void dismissReport(Integer idReview, Integer idUser) {
        ReviewReportKey key = new ReviewReportKey(idUser, idReview);
        if (!reviewReportRepository.existsById(key)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Signalement introuvable.");
        }
        reviewReportRepository.deleteById(key);
    }
}
