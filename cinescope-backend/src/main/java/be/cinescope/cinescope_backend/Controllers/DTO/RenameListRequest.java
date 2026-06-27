package be.cinescope.cinescope_backend.Controllers.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RenameListRequest {

    @NotBlank
    @Size(max = 100)
    private String nameList;

    public String getNameList() {
        return nameList;
    }

    public void setNameList(String nameList) {
        this.nameList = nameList;
    }
}
