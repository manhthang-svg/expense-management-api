package spring.security.dto.request;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import spring.security.enums.TransactionType;

@Data
public class ExpenseCategoryRequest {
    @NotBlank(message = "Tên danh mục không được để trống")
    @Size(max = 50, message = "Tên danh mục không được vượt quá 50 ký tự")
    private String name;

    @Size(max = 16, message = "Biểu tượng không hợp lệ")
    private String icon;

    @Pattern(regexp = "^#[0-9A-Fa-f]{6}$", message = "Màu sắc phải có dạng #RRGGBB")
    private String color;

    @jakarta.validation.constraints.NotNull(message = "Vui lòng chọn loại danh mục")
    private TransactionType type;

    @PositiveOrZero(message = "Hạn mức không được âm")
    @Digits(integer = 13, fraction = 2, message = "Hạn mức không hợp lệ")
    private BigDecimal monthlyBudget;
}
