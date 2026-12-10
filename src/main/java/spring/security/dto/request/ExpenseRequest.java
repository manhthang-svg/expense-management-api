package spring.security.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;
import spring.security.enums.TransactionType;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ExpenseRequest {
    @NotBlank(message = "Nội dung chi tiêu không được để trống")
    @Size(max = 255, message = "Nội dung không được vượt quá 255 ký tự")
    private String description;

    @NotNull(message = "Số tiền không được để trống")
    @DecimalMin(value = "0.01", message = "Số tiền phải lớn hơn 0")
    @Digits(integer = 13, fraction = 2, message = "Số tiền không hợp lệ")
    private BigDecimal amount;

    @NotNull(message = "Vui lòng chọn loại giao dịch")
    private TransactionType type;

    @NotNull(message = "Ngày chi tiêu không được để trống")
    private LocalDate expenseDate;

    @NotNull(message = "Vui lòng chọn danh mục")
    private Long categoryId;
}
