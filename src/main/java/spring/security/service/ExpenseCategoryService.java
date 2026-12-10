package spring.security.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import spring.security.dto.request.ExpenseCategoryRequest;
import spring.security.dto.response.ExpenseCategoryResponse;
import spring.security.entity.ExpenseCategory;
import spring.security.enums.ErrorCode;
import spring.security.enums.TransactionType;
import spring.security.exceptions.AppException;
import spring.security.repository.ExpenseCategoryRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseCategoryService {
    private final ExpenseCategoryRepository categoryRepository;

    @Transactional(readOnly = true)
    public List<ExpenseCategoryResponse> getAll() {
        return categoryRepository.findAllByDeletedFalseOrderByNameAsc().stream().map(this::toResponse).toList();
    }

    @Transactional
    public ExpenseCategoryResponse create(ExpenseCategoryRequest request) {
        ExpenseCategory category = ExpenseCategory.builder()
                .name(request.getName().trim())
                .icon(normalizeIcon(request.getIcon()))
                .color(normalizeColor(request.getColor()))
                .type(request.getType())
                .monthlyBudget(normalizeBudget(request))
                .build();
        return toResponse(categoryRepository.save(category));
    }

    @Transactional
    public ExpenseCategoryResponse update(Long id, ExpenseCategoryRequest request) {
        ExpenseCategory category = findActive(id);
        category.setName(request.getName().trim());
        category.setIcon(normalizeIcon(request.getIcon()));
        category.setColor(normalizeColor(request.getColor()));
        category.setType(request.getType());
        category.setMonthlyBudget(normalizeBudget(request));
        return toResponse(categoryRepository.save(category));
    }

    @Transactional
    public void delete(Long id) {
        ExpenseCategory category = findActive(id);
        category.setDeleted(true);
        categoryRepository.save(category);
    }

    public ExpenseCategory findActive(Long id) {
        return categoryRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_FOUND));
    }

    public ExpenseCategory findActive(Long id, TransactionType type) {
        ExpenseCategory category = findActive(id);
        if (category.getType() != type) {
            throw new AppException(ErrorCode.CATEGORY_TYPE_MISMATCH);
        }
        return category;
    }

    // Budgets only apply to spending categories; 0 or empty clears the limit.
    private BigDecimal normalizeBudget(ExpenseCategoryRequest request) {
        BigDecimal budget = request.getMonthlyBudget();
        if (request.getType() != TransactionType.EXPENSE || budget == null || budget.signum() <= 0) {
            return null;
        }
        return budget;
    }

    private String normalizeIcon(String icon) {
        return icon == null || icon.isBlank() ? "✨" : icon.trim();
    }

    private String normalizeColor(String color) {
        return color == null || color.isBlank() ? "#1F6B45" : color.toUpperCase();
    }

    public ExpenseCategoryResponse toResponse(ExpenseCategory category) {
        return ExpenseCategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .icon(category.getIcon())
                .color(category.getColor())
                .type(category.getType())
                .monthlyBudget(category.getMonthlyBudget())
                .build();
    }
}
