package be.cinescope.cinescope_backend.Controllers.DTO;

import java.time.LocalDateTime;

import be.cinescope.cinescope_backend.Model.BL.Activity;

public class ActivityResponse {

    private Integer idActivity;
    private Integer idUser;
    private String usernameUser;
    private String typeActivity;
    private MovieSummaryResponse movie;
    private LocalDateTime createdAtActivity;

    public static ActivityResponse from(Activity activity) {
        ActivityResponse response = new ActivityResponse();
        response.idActivity = activity.getIdActivity();
        response.idUser = activity.getUser().getIdUser();
        response.usernameUser = activity.getUser().getUsernameUser();
        response.typeActivity = activity.getTypeActivity().name();
        response.movie = MovieSummaryResponse.from(activity.getMovie());
        response.createdAtActivity = activity.getCreatedAtActivity();
        return response;
    }

    public Integer getIdActivity() {
        return idActivity;
    }

    public void setIdActivity(Integer idActivity) {
        this.idActivity = idActivity;
    }

    public Integer getIdUser() {
        return idUser;
    }

    public void setIdUser(Integer idUser) {
        this.idUser = idUser;
    }

    public String getUsernameUser() {
        return usernameUser;
    }

    public void setUsernameUser(String usernameUser) {
        this.usernameUser = usernameUser;
    }

    public String getTypeActivity() {
        return typeActivity;
    }

    public void setTypeActivity(String typeActivity) {
        this.typeActivity = typeActivity;
    }

    public MovieSummaryResponse getMovie() {
        return movie;
    }

    public void setMovie(MovieSummaryResponse movie) {
        this.movie = movie;
    }

    public LocalDateTime getCreatedAtActivity() {
        return createdAtActivity;
    }

    public void setCreatedAtActivity(LocalDateTime createdAtActivity) {
        this.createdAtActivity = createdAtActivity;
    }
}
