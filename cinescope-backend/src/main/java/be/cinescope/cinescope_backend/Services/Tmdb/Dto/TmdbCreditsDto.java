package be.cinescope.cinescope_backend.Services.Tmdb.Dto;

import java.util.List;

public class TmdbCreditsDto {

    private List<TmdbCastMemberDto> cast;
    private List<TmdbCrewMemberDto> crew;

    public List<TmdbCastMemberDto> getCast() {
        return cast;
    }

    public void setCast(List<TmdbCastMemberDto> cast) {
        this.cast = cast;
    }

    public List<TmdbCrewMemberDto> getCrew() {
        return crew;
    }

    public void setCrew(List<TmdbCrewMemberDto> crew) {
        this.crew = crew;
    }
}
