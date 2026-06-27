package be.cinescope.cinescope_backend.Model.IntermediateTable;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class ReviewReportKey implements Serializable {

    @Column(name = "id_user")
    private Integer idUser;

    @Column(name = "id_review")
    private Integer idReview;

    public ReviewReportKey() {
    }

    public ReviewReportKey(Integer idUser, Integer idReview) {
        this.idUser = idUser;
        this.idReview = idReview;
    }

    public Integer getIdUser() {
        return idUser;
    }

    public void setIdUser(Integer idUser) {
        this.idUser = idUser;
    }

    public Integer getIdReview() {
        return idReview;
    }

    public void setIdReview(Integer idReview) {
        this.idReview = idReview;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((idUser == null) ? 0 : idUser.hashCode());
        result = prime * result + ((idReview == null) ? 0 : idReview.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        ReviewReportKey other = (ReviewReportKey) obj;
        if (idUser == null) {
            if (other.idUser != null)
                return false;
        } else if (!idUser.equals(other.idUser))
            return false;
        if (idReview == null) {
            if (other.idReview != null)
                return false;
        } else if (!idReview.equals(other.idReview))
            return false;
        return true;
    }
}
