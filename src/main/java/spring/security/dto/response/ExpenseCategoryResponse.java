package spring.security.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ExpenseCategoryResponse {
    private Long id;
    private String name;
    private String icon;
    private String color;
}
