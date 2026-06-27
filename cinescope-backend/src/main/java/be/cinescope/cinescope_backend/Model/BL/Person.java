package be.cinescope.cinescope_backend.Model.BL;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "person")
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_person")
    private Integer idPerson;

    @Column(name = "tmdb_id_person", unique = true)
    private Integer tmdbIdPerson;

    @Column(name = "name_person", length = 255, nullable = false)
    private String namePerson;

    @Column(name = "profile_path_person", length = 255)
    private String profilePathPerson;

    public Person() {
    }

    public Person(String namePerson) {
        this.namePerson = namePerson;
    }

    public Integer getIdPerson() {
        return idPerson;
    }

    public void setIdPerson(Integer idPerson) {
        this.idPerson = idPerson;
    }

    public Integer getTmdbIdPerson() {
        return tmdbIdPerson;
    }

    public void setTmdbIdPerson(Integer tmdbIdPerson) {
        this.tmdbIdPerson = tmdbIdPerson;
    }

    public String getNamePerson() {
        return namePerson;
    }

    public void setNamePerson(String namePerson) {
        this.namePerson = namePerson;
    }

    public String getProfilePathPerson() {
        return profilePathPerson;
    }

    public void setProfilePathPerson(String profilePathPerson) {
        this.profilePathPerson = profilePathPerson;
    }
}
