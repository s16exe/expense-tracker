package in.subramanyachar.expense_tracker_backend.repository;

import in.subramanyachar.expense_tracker_backend.model.MainUserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MainUserModelRepository extends JpaRepository<MainUserModel, Long> {
    Optional<MainUserModel> findByEmail(String email);
}
