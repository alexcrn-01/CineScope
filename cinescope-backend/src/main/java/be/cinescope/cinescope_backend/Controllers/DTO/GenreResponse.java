package be.cinescope.cinescope_backend.Controllers.DTO;

import be.cinescope.cinescope_backend.Model.BL.Genre;

public class GenreResponse {

    private Integer idGenre;
    private String nameGenre;

    public static GenreResponse from(Genre genre) {
        GenreResponse response = new GenreResponse();
        response.idGenre = genre.getIdGenre();
        response.nameGenre = genre.getNameGenre();
        return response;
    }

    public Integer getIdGenre() {
        return idGenre;
    }

    public void setIdGenre(Integer idGenre) {
        this.idGenre = idGenre;
    }

    public String getNameGenre() {
        return nameGenre;
    }

    public void setNameGenre(String nameGenre) {
        this.nameGenre = nameGenre;
    }
}
