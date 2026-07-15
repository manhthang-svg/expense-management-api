package spring.security.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import spring.security.dto.request.ExpenseRequest;
import spring.security.dto.response.ApiResponse;
import spring.security.dto.response.ExpenseResponse;
import spring.security.dto.response.ExpenseSummaryResponse;
import spring.security.service.ExpenseService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
@Tag(name = "Expenses", description = "Quản lý chi tiêu theo lịch")
public class ExpenseController {
    private final ExpenseService expenseService;

    @GetMapping
    @Operation(summary = "Lấy chi tiêu trong khoảng ngày")
    public ResponseEntity<ApiResponse<List<ExpenseResponse>>> getExpenses(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(ApiResponse.success(expenseService.getExpenses(startDate, endDate)));
    }

    @GetMapping("/summary")
    @Operation(summary = "Tính tổng theo ngày và khoảng thời gian")
    public ResponseEntity<ApiResponse<ExpenseSummaryResponse>> getSummary(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(ApiResponse.success(expenseService.getSummary(startDate, endDate)));
    }

    @PostMapping
    @Operation(summary = "Thêm khoản chi")
    public ResponseEntity<ApiResponse<ExpenseResponse>> create(@RequestBody @Valid ExpenseRequest request) {
        return ResponseEntity.ok(ApiResponse.success(expenseService.create(request)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Sửa khoản chi")
    public ResponseEntity<ApiResponse<ExpenseResponse>> update(
            @PathVariable Long id, @RequestBody @Valid ExpenseRequest request) {
        return ResponseEntity.ok(ApiResponse.success(expenseService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Xóa khoản chi")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        expenseService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
