package be.cinescope.cinescope_backend.Controllers.DTO;

import be.cinescope.cinescope_backend.Model.BL.Person;

public class PersonResponse {

    private Integer idPerson;
    private String namePerson;
    private String profilePathPerson;

    public static PersonResponse from(Person person) {
        PersonResponse response = new PersonResponse();
        response.idPerson = person.getIdPerson();
        response.namePerson = person.getNamePerson();
        response.profilePathPerson = person.getProfilePathPerson();
        return response;
    }

    public Integer getIdPerson() {
        return idPerson;
    }

    public void setIdPerson(Integer idPerson) {
        this.idPerson = idPerson;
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
