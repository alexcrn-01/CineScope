package be.cinescope.cinescope_backend.Controllers.DTO;

import jakarta.validation.constraints.Size;

public class ReportRequest {

    @Size(max = 255)
    private String reasonReviewReport;

    public String getReasonReviewReport() {
        return reasonReviewReport;
    }

    public void setReasonReviewReport(String reasonReviewReport) {
        this.reasonReviewReport = reasonReviewReport;
    }
}
