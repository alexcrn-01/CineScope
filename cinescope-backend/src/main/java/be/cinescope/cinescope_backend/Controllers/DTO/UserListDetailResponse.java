package be.cinescope.cinescope_backend.Controllers.DTO;

import java.time.LocalDateTime;
import java.util.List;

import be.cinescope.cinescope_backend.Model.BL.UserList;

public class UserListDetailResponse {

    private Integer idList;
    private String nameList;
    private LocalDateTime createdAtList;
    private List<MovieSummaryResponse> movies;

    public static UserListDetailResponse from(UserList list) {
        UserListDetailResponse response = new UserListDetailResponse();
        response.idList = list.getIdList();
        response.nameList = list.getNameList();
        response.createdAtList = list.getCreatedAtList();
        response.movies = list.getMovies().stream()
                .map(entry -> MovieSummaryResponse.from(entry.getMovie()))
                .toList();
        return response;
    }

    public Integer getIdList() {
        return idList;
    }

    public void setIdList(Integer idList) {
        this.idList = idList;
    }

    public String getNameList() {
        return nameList;
    }

    public void setNameList(String nameList) {
        this.nameList = nameList;
    }

    public LocalDateTime getCreatedAtList() {
        return createdAtList;
    }

    public void setCreatedAtList(LocalDateTime createdAtList) {
        this.createdAtList = createdAtList;
    }

    public List<MovieSummaryResponse> getMovies() {
        return movies;
    }

    public void setMovies(List<MovieSummaryResponse> movies) {
        this.movies = movies;
    }
}
