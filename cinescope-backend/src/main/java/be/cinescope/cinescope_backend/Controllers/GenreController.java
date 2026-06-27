package be.cinescope.cinescope_backend.Controllers;

import java.util.Comparator;
import java.util.List;
import java.util.stream.StreamSupport;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import be.cinescope.cinescope_backend.Controllers.DTO.GenreResponse;
import be.cinescope.cinescope_backend.Model.Repositories.GenreRepository;

@RestController
@RequestMapping("/api/genres")
public class GenreController {

    private final GenreRepository genreRepository;

    public GenreController(GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    // CrudRepository.findAll() retourne un Iterable, StreamSupport permet de le convertir en stream.
    @GetMapping
    public List<GenreResponse> getGenres() {
        return StreamSupport.stream(genreRepository.findAll().spliterator(), false)
                .map(GenreResponse::from)
                .sorted(Comparator.comparing(GenreResponse::getNameGenre))
                .collect(java.util.stream.Collectors.toList());
    }
}
