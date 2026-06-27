package be.cinescope.cinescope_backend.Model.IntermediateTable;

import be.cinescope.cinescope_backend.Model.BL.Movie;
import be.cinescope.cinescope_backend.Model.BL.Person;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name = "movie_cast")
public class MovieCast {

    @EmbeddedId
    private MovieCastKey id;

    @ManyToOne
    @MapsId("idMovie")
    @JoinColumn(name = "id_movie")
    private Movie movie;

    @ManyToOne
    @MapsId("idPerson")
    @JoinColumn(name = "id_person")
    private Person person;

    public MovieCast() {
    }

    public MovieCast(Movie movie, Person person) {
        this.id = new MovieCastKey(movie.getIdMovie(), person.getIdPerson());
        this.movie = movie;
        this.person = person;
    }

    public MovieCastKey getId() {
        return id;
    }

    public void setId(MovieCastKey id) {
        this.id = id;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }
}
