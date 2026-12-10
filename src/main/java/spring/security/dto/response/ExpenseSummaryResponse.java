package spring.security.dto.response;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

@Data
@Builder
public class ExpenseSummaryResponse {
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal total;
    private Map<LocalDate, BigDecimal> dailyTotals;
    private BigDecimal totalExpense;
    private BigDecimal totalIncome;
    private BigDecimal balance;
    private Map<LocalDate, BigDecimal> dailyExpenseTotals;
    private Map<LocalDate, BigDecimal> dailyIncomeTotals;
}
