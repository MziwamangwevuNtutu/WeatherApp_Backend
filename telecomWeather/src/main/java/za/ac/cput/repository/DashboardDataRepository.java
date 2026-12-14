package za.ac.cput.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.ac.cput.domain.DashboardData;
import java.util.List;

public interface DashboardDataRepository extends JpaRepository<DashboardData, Long> {
    List<DashboardData> findTop10ByCityIgnoreCaseOrderBySavedAtDesc(String city);
}