package in.subramanyachar.expense_tracker_backend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String category;

    // 'date' is a SQL reserved keyword, so it's safer to rename the column
    @Column(name = "transaction_date")
    private LocalDate date;

    // BigDecimal is highly recommended over Double for financial accuracy
    private BigDecimal amount;

    // Maps the foreign key to the 'username' column in the users table
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "email", referencedColumnName = "email", nullable = false)
    @JsonIgnore // Prevents infinite loops when returning JSON in REST APIs
    private MainUserModel user;
}
