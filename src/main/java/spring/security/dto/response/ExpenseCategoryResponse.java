package spring.security.dto.response;

import java.math.BigDecimal;
import lombok.Builder;
import lombok.Data;
import spring.security.enums.TransactionType;

@Data
@Builder
public class ExpenseCategoryResponse {
    private Long id;
    private String name;
    private String icon;
    private String color;
    private TransactionType type;
    private BigDecimal monthlyBudget;
}
