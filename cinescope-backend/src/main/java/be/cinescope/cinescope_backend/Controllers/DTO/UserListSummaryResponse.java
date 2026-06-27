package be.cinescope.cinescope_backend.Controllers.DTO;

import java.time.LocalDateTime;

import be.cinescope.cinescope_backend.Model.BL.UserList;

public class UserListSummaryResponse {

    private Integer idList;
    private String nameList;
    private int movieCount;
    private LocalDateTime createdAtList;

    public static UserListSummaryResponse from(UserList list) {
        UserListSummaryResponse response = new UserListSummaryResponse();
        response.idList = list.getIdList();
        response.nameList = list.getNameList();
        response.movieCount = list.getMovies().size();
        response.createdAtList = list.getCreatedAtList();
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

    public int getMovieCount() {
        return movieCount;
    }

    public void setMovieCount(int movieCount) {
        this.movieCount = movieCount;
    }

    public LocalDateTime getCreatedAtList() {
        return createdAtList;
    }

    public void setCreatedAtList(LocalDateTime createdAtList) {
        this.createdAtList = createdAtList;
    }
}
