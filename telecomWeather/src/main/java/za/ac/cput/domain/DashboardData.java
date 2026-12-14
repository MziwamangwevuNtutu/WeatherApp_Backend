package za.ac.cput.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "dashboard_data")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class DashboardData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;
    private double temperature;
    private int humidity;

    @Column(name = "weather_condition")
    private String weatherCondition;

    @Column(nullable = false)
    private Instant savedAt;

    @PrePersist
    public void onCreate() {
        if (this.savedAt == null) {
            this.savedAt = Instant.now();
        }
    }
}