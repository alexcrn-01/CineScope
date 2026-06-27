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
@Table(name = "movie_director")
public class MovieDirector {

    @EmbeddedId
    private MovieDirectorKey id;

    @ManyToOne
    @MapsId("idMovie")
    @JoinColumn(name = "id_movie")
    private Movie movie;

    @ManyToOne
    @MapsId("idPerson")
    @JoinColumn(name = "id_person")
    private Person person;

    public MovieDirector() {
    }

    public MovieDirector(Movie movie, Person person) {
        this.id = new MovieDirectorKey(movie.getIdMovie(), person.getIdPerson());
        this.movie = movie;
        this.person = person;
    }

    public MovieDirectorKey getId() {
        return id;
    }

    public void setId(MovieDirectorKey id) {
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
