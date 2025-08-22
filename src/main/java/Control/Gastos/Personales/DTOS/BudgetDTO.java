package Control.Gastos.Personales.DTOS;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BudgetDTO {
    private int id;
    private double amount;
    private String description;
    private LocalDate dateStart;
    private LocalDate dateEnd;
    private int userId;


}
