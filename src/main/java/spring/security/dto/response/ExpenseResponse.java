package spring.security.dto.response;

import lombok.Builder;
import lombok.Data;
import spring.security.enums.TransactionType;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

@Data
@Builder
public class ExpenseResponse {
    private Long id;
    private String description;
    private BigDecimal amount;
    private TransactionType type;
    private LocalDate expenseDate;
    private ExpenseCategoryResponse category;
    private Instant createdAt;
}
