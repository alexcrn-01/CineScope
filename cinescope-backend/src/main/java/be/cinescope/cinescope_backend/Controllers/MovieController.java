package be.cinescope.cinescope_backend.Controllers;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import be.cinescope.cinescope_backend.Controllers.DTO.MovieDetailResponse;
import be.cinescope.cinescope_backend.Controllers.DTO.MovieSummaryResponse;
import be.cinescope.cinescope_backend.Controllers.DTO.PageResponse;
import be.cinescope.cinescope_backend.Services.MovieService;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping
    public PageResponse<MovieSummaryResponse> getMovies(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Integer genreId,
            @RequestParam(required = false) Integer year,
            @PageableDefault(size = 20, sort = "titleMovie") Pageable pageable) {
        return PageResponse.from(movieService.search(search, genreId, year, pageable).map(MovieSummaryResponse::from));
    }

    @GetMapping("/{id}")
    public MovieDetailResponse getMovie(@PathVariable Integer id) {
        return movieService.getDetail(id);
    }
}
