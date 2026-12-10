package spring.security.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import spring.security.dto.request.ExpenseRequest;
import spring.security.dto.response.ExpenseResponse;
import spring.security.dto.response.ExpenseSummaryResponse;
import spring.security.entity.Expense;
import spring.security.enums.ErrorCode;
import spring.security.enums.TransactionType;
import spring.security.exceptions.AppException;
import spring.security.repository.ExpenseRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final ExpenseCategoryService categoryService;

    @Transactional(readOnly = true)
    public List<ExpenseResponse> getExpenses(LocalDate startDate, LocalDate endDate) {
        validateDateRange(startDate, endDate);
        return expenseRepository
                .findAllByExpenseDateBetweenAndDeletedFalseOrderByExpenseDateAscCreatedAtAsc(startDate, endDate)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ExpenseSummaryResponse getSummary(LocalDate startDate, LocalDate endDate) {
        List<ExpenseResponse> expenses = getExpenses(startDate, endDate);
        Map<LocalDate, BigDecimal> dailyExpenseTotals = new LinkedHashMap<>();
        Map<LocalDate, BigDecimal> dailyIncomeTotals = new LinkedHashMap<>();
        expenses.forEach(expense -> {
            Map<LocalDate, BigDecimal> target = expense.getType() == TransactionType.INCOME
                    ? dailyIncomeTotals
                    : dailyExpenseTotals;
            target.merge(expense.getExpenseDate(), expense.getAmount(), BigDecimal::add);
        });
        BigDecimal totalExpense = dailyExpenseTotals.values().stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal totalIncome = dailyIncomeTotals.values().stream().reduce(BigDecimal.ZERO, BigDecimal::add);

        return ExpenseSummaryResponse.builder()
                .startDate(startDate)
                .endDate(endDate)
                .total(totalExpense)
                .dailyTotals(dailyExpenseTotals)
                .totalExpense(totalExpense)
                .totalIncome(totalIncome)
                .balance(totalIncome.subtract(totalExpense))
                .dailyExpenseTotals(dailyExpenseTotals)
                .dailyIncomeTotals(dailyIncomeTotals)
                .build();
    }

    @Transactional
    public ExpenseResponse create(ExpenseRequest request) {
        Expense expense = Expense.builder()
                .description(request.getDescription().trim())
                .amount(request.getAmount())
                .type(request.getType())
                .expenseDate(request.getExpenseDate())
                .category(categoryService.findActive(request.getCategoryId(), request.getType()))
                .build();
        return toResponse(expenseRepository.save(expense));
    }

    @Transactional
    public ExpenseResponse update(Long id, ExpenseRequest request) {
        Expense expense = findExpense(id);
        expense.setDescription(request.getDescription().trim());
        expense.setAmount(request.getAmount());
        expense.setType(request.getType());
        expense.setExpenseDate(request.getExpenseDate());
        expense.setCategory(categoryService.findActive(request.getCategoryId(), request.getType()));
        return toResponse(expenseRepository.save(expense));
    }

    @Transactional
    public void delete(Long id) {
        Expense expense = findExpense(id);
        expense.setDeleted(true);
        expenseRepository.save(expense);
    }

    private Expense findExpense(Long id) {
        return expenseRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new AppException(ErrorCode.EXPENSE_NOT_FOUND));
    }

    private void validateDateRange(LocalDate startDate, LocalDate endDate) {
        if (startDate.isAfter(endDate)) {
            throw new AppException(ErrorCode.INVALID_DATE_RANGE);
        }
    }

    private ExpenseResponse toResponse(Expense expense) {
        return ExpenseResponse.builder()
                .id(expense.getId())
                .description(expense.getDescription())
                .amount(expense.getAmount())
                .type(expense.getType())
                .expenseDate(expense.getExpenseDate())
                .category(categoryService.toResponse(expense.getCategory()))
                .createdAt(expense.getCreatedAt())
                .build();
    }
}
