package Control.Gastos.Personales.DTOS;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SavingsDTO {
    private int id;
    private String name;
    private BigDecimal amount;
    private LocalDate date;
    private int userId;
}
