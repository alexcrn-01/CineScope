package be.cinescope.cinescope_backend.Services.Tmdb;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import be.cinescope.cinescope_backend.Services.Tmdb.Dto.TmdbGenreListResponse;
import be.cinescope.cinescope_backend.Services.Tmdb.Dto.TmdbMovieDetailDto;
import be.cinescope.cinescope_backend.Services.Tmdb.Dto.TmdbMovieListResponse;

// Client HTTP vers l'API TMDB. Le RestClient est configure une seule fois a l'injection.
@Component
public class TmdbClient {

    private final RestClient restClient;
    private final String apiKey;

    public TmdbClient(@Value("${tmdb.api-key}") String apiKey, @Value("${tmdb.base-url}") String baseUrl) {
        this.apiKey = apiKey;
        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("Accept", "application/json")
                .build();
    }

    // Recupere la liste des genres de films en francais.
    public TmdbGenreListResponse fetchGenres() {
        return restClient.get()
                .uri("/genre/movie/list?language=fr-FR&api_key={apiKey}", apiKey)
                .retrieve()
                .body(TmdbGenreListResponse.class);
    }

    // Recupere une page de films depuis une liste TMDB (popular, top_rated, now_playing, upcoming).
    public TmdbMovieListResponse fetchMovieList(String list, int page) {
        return restClient.get()
                .uri("/movie/{list}?language=fr-FR&page={page}&api_key={apiKey}", list, page, apiKey)
                .retrieve()
                .body(TmdbMovieListResponse.class);
    }

    // append_to_response=credits recupere le casting et la crew dans le meme appel que les details du film.
    public TmdbMovieDetailDto fetchMovieDetail(Integer tmdbMovieId) {
        return restClient.get()
                .uri("/movie/{id}?language=fr-FR&append_to_response=credits&api_key={apiKey}", tmdbMovieId, apiKey)
                .retrieve()
                .body(TmdbMovieDetailDto.class);
    }
}
