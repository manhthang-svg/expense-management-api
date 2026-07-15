package spring.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.security.entity.Expense;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findAllByExpenseDateBetweenAndDeletedFalseOrderByExpenseDateAscCreatedAtAsc(
            LocalDate startDate, LocalDate endDate);
    Optional<Expense> findByIdAndDeletedFalse(Long id);
}
