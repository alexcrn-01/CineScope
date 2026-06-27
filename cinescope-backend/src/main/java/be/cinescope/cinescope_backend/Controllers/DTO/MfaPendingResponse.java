package be.cinescope.cinescope_backend.Controllers.DTO;

public class MfaPendingResponse {

    private final boolean mfaPending = true;
    private final String message = "Un code de vérification a été envoyé à votre adresse email.";

    public boolean isMfaPending() { return mfaPending; }
    public String getMessage() { return message; }
}
