package in.subramanyachar.expense_tracker_backend.controller;

import in.subramanyachar.expense_tracker_backend.model.Transaction;
import in.subramanyachar.expense_tracker_backend.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.security.Principal;
import java.util.List;


@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("api/user")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @GetMapping("transactions")
    public ResponseEntity<?> getAllTransactions(Principal principal) {
        String email = principal.getName();

        List<Transaction> transactions = transactionService.getAllTransactions(email).reversed();
        return ResponseEntity.status(200).body(transactions);
    }

    @PostMapping("transactions")
    public ResponseEntity<?> addTransaction(@RequestBody Transaction transaction, Principal principal) {
        String email = principal.getName();

        Integer status = transactionService.addTransaction(transaction, email);

        return ResponseEntity.status(status).body(transaction);

    }

    @GetMapping("/expense")
    public ResponseEntity<?> getExpense(Principal principal) {
        String email = principal.getName();
        BigDecimal totalExpense = transactionService.getTotalExpense(email);

        return ResponseEntity.status(200).body(totalExpense);


    }


}
