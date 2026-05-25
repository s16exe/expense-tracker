package in.subramanyachar.expense_tracker_backend.repository;

import in.subramanyachar.expense_tracker_backend.model.MainUserModel;
import in.subramanyachar.expense_tracker_backend.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByUserEmail(String email);
}
