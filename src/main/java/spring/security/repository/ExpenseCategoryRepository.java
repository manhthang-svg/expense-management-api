package spring.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.security.entity.ExpenseCategory;

import java.util.List;
import java.util.Optional;

public interface ExpenseCategoryRepository extends JpaRepository<ExpenseCategory, Long> {
    List<ExpenseCategory> findAllByDeletedFalseOrderByNameAsc();
    Optional<ExpenseCategory> findByIdAndDeletedFalse(Long id);
}
