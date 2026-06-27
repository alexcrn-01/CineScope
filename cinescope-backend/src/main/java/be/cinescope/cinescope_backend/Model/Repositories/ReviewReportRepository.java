package be.cinescope.cinescope_backend.Model.Repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import be.cinescope.cinescope_backend.Model.IntermediateTable.ReviewReport;
import be.cinescope.cinescope_backend.Model.IntermediateTable.ReviewReportKey;

public interface ReviewReportRepository
        extends PagingAndSortingRepository<ReviewReport, ReviewReportKey>, CrudRepository<ReviewReport, ReviewReportKey> {
}
