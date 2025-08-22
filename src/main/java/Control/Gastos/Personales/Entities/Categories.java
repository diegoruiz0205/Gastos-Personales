package Control.Gastos.Personales.Entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Categories {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String description;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Users user_id;

    @OneToMany(mappedBy = "bills", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Bills> gastos;
}
