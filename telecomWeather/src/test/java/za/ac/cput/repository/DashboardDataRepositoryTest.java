package za.ac.cput.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import za.ac.cput.domain.DashboardData;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
// No @Transactional -> Data stays in MySQL so you can see it in Workbench!
class DashboardDataRepositoryTest {

    @Autowired
    private DashboardDataRepository repository;

    @Test
    void testSaveAndRetrieve() {
        // 1. Arrange (Create a weather reading)
        DashboardData data = DashboardData.builder()
                .city("Johannesburg")
                .temperature(25.0)
                .humidity(40)
                .weatherCondition("Sunny")
                .build();

        // 2. Act (Save to DB)
        DashboardData savedData = repository.save(data);

        // 3. Assert (Verify it worked)
        assertNotNull(savedData.getId(), "MySQL should generate an ID");
        assertEquals("Johannesburg", savedData.getCity());
        assertNotNull(savedData.getSavedAt(), "Timestamp should be set automatically");

        System.out.println("✅ Repository Test: Saved Johannesburg data with ID: " + savedData.getId());
    }

    @Test
    void testFindHistory() throws InterruptedException {
        // Save two readings with a slight delay to ensure order
        repository.save(DashboardData.builder()
                .city("Durban").temperature(22.0).humidity(70).weatherCondition("Rainy").build());

        Thread.sleep(50);

        repository.save(DashboardData.builder()
                .city("Durban").temperature(23.0).humidity(65).weatherCondition("Cloudy").build());

        // Fetch history
        List<DashboardData> history = repository.findTop10ByCityIgnoreCaseOrderBySavedAtDesc("Durban");

        // Verify we got the data back
        assertTrue(history.size() >= 2, "Should find at least 2 records for Durban");
        System.out.println("✅ Repository Test: Found " + history.size() + " records for Durban.");
    }
}