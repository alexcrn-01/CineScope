package be.cinescope.cinescope_backend.Services.Tmdb.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TmdbCrewMemberDto {

    private Integer id;
    private String name;
    private String job;

    @JsonProperty("profile_path")
    private String profilePath;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }

    public String getProfilePath() {
        return profilePath;
    }

    public void setProfilePath(String profilePath) {
        this.profilePath = profilePath;
    }
}
