package be.cinescope.cinescope_backend.Controllers.DTO;

public class ImportResultResponse {

    private final int genresSynced;
    private final int moviesCreated;
    private final int moviesUpdated;

    public ImportResultResponse(int genresSynced, int moviesCreated, int moviesUpdated) {
        this.genresSynced = genresSynced;
        this.moviesCreated = moviesCreated;
        this.moviesUpdated = moviesUpdated;
    }

    public int getGenresSynced() {
        return genresSynced;
    }

    public int getMoviesCreated() {
        return moviesCreated;
    }

    public int getMoviesUpdated() {
        return moviesUpdated;
    }
}
