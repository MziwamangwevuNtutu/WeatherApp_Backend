package za.ac.cput.controller;

import org.springframework.web.bind.annotation.*;
import za.ac.cput.domain.DashboardData;
import za.ac.cput.dto.ForecastPoint;
import za.ac.cput.dto.HealthInfo;
import za.ac.cput.service.DashboardService;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/dashboard")
    public DashboardData getDashboard(@RequestParam String city) {
        return dashboardService.getDashboardData(city);
    }

    @GetMapping("/history")
    public List<DashboardData> getHistory(@RequestParam String city) {
        return dashboardService.getHistory(city);
    }

    // ---- NEW: feeds the frontend tabs ----
    @GetMapping("/hourly")
    public List<ForecastPoint> getHourly(@RequestParam String city) {
        return dashboardService.getHourlyForecast(city);
    }

    @GetMapping("/forecast")
    public List<ForecastPoint> get7Day(@RequestParam String city) {
        return dashboardService.get7DayForecast(city);
    }

    @GetMapping("/monthly")
    public List<ForecastPoint> getMonthly(@RequestParam String city) {
        return dashboardService.getMonthlySummary(city);
    }

    @GetMapping("/health")
    public HealthInfo getHealth(@RequestParam String city) {
        return dashboardService.getHealthInfo(city);
    }
}