package be.cinescope.cinescope_backend.Services;

import java.time.LocalDate;

import org.springframework.data.jpa.domain.Specification;

import be.cinescope.cinescope_backend.Model.BL.Movie;
import be.cinescope.cinescope_backend.Model.IntermediateTable.MovieGenre;
import jakarta.persistence.criteria.Subquery;

// Classe utilitaire : constructeur prive, methodes statiques uniquement.
public final class MovieSpecifications {

    private MovieSpecifications() {
    }

    // Recherche insensible a la casse sur le titre du film.
    public static Specification<Movie> titleContains(String search) {
        String pattern = "%" + search.toLowerCase() + "%";
        return (root, query, cb) -> cb.like(cb.lower(root.get("titleMovie")), pattern);
    }

    // Sous-requete sur movie_genre : un JOIN direct en Specification creerait des doublons de resultats.
    public static Specification<Movie> hasGenre(Integer idGenre) {
        return (root, query, cb) -> {
            Subquery<Integer> subquery = query.subquery(Integer.class);
            var movieGenre = subquery.from(MovieGenre.class);
            subquery.select(movieGenre.get("id").get("idMovie"))
                    .where(cb.equal(movieGenre.get("genre").get("idGenre"), idGenre));
            return root.get("idMovie").in(subquery);
        };
    }

    // Plage du 1er janvier au 31 decembre de l'annee demandee.
    public static Specification<Movie> releasedInYear(Integer year) {
        LocalDate start = LocalDate.of(year, 1, 1);
        LocalDate end = LocalDate.of(year, 12, 31);
        return (root, query, cb) -> cb.between(root.get("releaseDateMovie"), start, end);
    }
}
