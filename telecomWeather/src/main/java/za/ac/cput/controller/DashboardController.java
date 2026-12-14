package za.ac.cput.controller;

import org.springframework.web.bind.annotation.*;
import za.ac.cput.domain.DashboardData;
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
}