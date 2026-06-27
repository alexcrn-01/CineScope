package be.cinescope.cinescope_backend.Services.Tmdb.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TmdbCastMemberDto {

    private Integer id;
    private String name;

    @JsonProperty("profile_path")
    private String profilePath;

    private Integer order;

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

    public String getProfilePath() {
        return profilePath;
    }

    public void setProfilePath(String profilePath) {
        this.profilePath = profilePath;
    }

    public Integer getOrder() {
        return order;
    }

    public void setOrder(Integer order) {
        this.order = order;
    }
}
