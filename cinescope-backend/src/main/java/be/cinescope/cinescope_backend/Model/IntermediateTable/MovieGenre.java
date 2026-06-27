package be.cinescope.cinescope_backend.Model.IntermediateTable;

import be.cinescope.cinescope_backend.Model.BL.Genre;
import be.cinescope.cinescope_backend.Model.BL.Movie;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name = "movie_genre")
public class MovieGenre {

    @EmbeddedId
    private MovieGenreKey id;

    @ManyToOne
    @MapsId("idMovie")
    @JoinColumn(name = "id_movie")
    private Movie movie;

    @ManyToOne
    @MapsId("idGenre")
    @JoinColumn(name = "id_genre")
    private Genre genre;

    public MovieGenre() {
    }

    public MovieGenre(Movie movie, Genre genre) {
        this.id = new MovieGenreKey(movie.getIdMovie(), genre.getIdGenre());
        this.movie = movie;
        this.genre = genre;
    }

    public MovieGenreKey getId() {
        return id;
    }

    public void setId(MovieGenreKey id) {
        this.id = id;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }
}
