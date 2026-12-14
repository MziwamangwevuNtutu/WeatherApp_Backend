package za.ac.cput.service;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import za.ac.cput.domain.DashboardData;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class DashboardServiceTest {

    @Autowired
    private DashboardService dashboardService;

    @Test
    @Order(1)
    void testGetRealWeatherData() {
        // This makes a REAL call to Open-Meteo. Ensure you have internet!
        DashboardData result = dashboardService.getDashboardData("London");

        assertNotNull(result, "Service should return data");
        assertNotNull(result.getId(), "Data should be saved to DB with an ID");
        assertEquals("London", result.getCity());

        // Since it's real data, we just check it's not null/empty
        assertNotNull(result.getWeatherCondition(), "Weather condition should be mapped from API code");

        System.out.println("✅ Service Test: Fetched real weather for London. Condition: " + result.getWeatherCondition());
    }

    @Test
    @Order(2)
    void testGetHistory() {
        // Fetch another reading to build history
        dashboardService.getDashboardData("London");

        List<DashboardData> history = dashboardService.getHistory("London");

        assertNotNull(history);
        assertTrue(history.size() >= 2, "Should have at least 2 London records now");

        System.out.println("✅ Service Test: History for London has " + history.size() + " records.");
    }
}