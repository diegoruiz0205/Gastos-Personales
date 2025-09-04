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
public class MonthyIncomeDTO {
    private int id;
    private BigDecimal amount;
    private String description;
    private LocalDate date;
    private int userId;
}
