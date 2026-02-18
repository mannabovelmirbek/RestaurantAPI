package peaksoft.restaurantapi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "stop_lists",
        uniqueConstraints = @UniqueConstraint(columnNames = {"menu_item_id", "date"}))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class StopList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String reason;

    @Column(nullable = false)
    private LocalDate date;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "menu_item_id", nullable = false, unique = true)
    private MenuItem menuItem;
}
