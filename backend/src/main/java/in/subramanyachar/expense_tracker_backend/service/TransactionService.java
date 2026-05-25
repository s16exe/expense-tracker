package in.subramanyachar.expense_tracker_backend.service;

import in.subramanyachar.expense_tracker_backend.model.MainUserModel;
import in.subramanyachar.expense_tracker_backend.model.Transaction;
import in.subramanyachar.expense_tracker_backend.repository.MainUserModelRepository;
import in.subramanyachar.expense_tracker_backend.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private MainUserModelRepository mainUserModelRepository;

    public List<Transaction> getAllTransactions(String email) {

        return transactionRepository.findByUserEmail(email);
    }

    public Integer addTransaction(Transaction transaction, String email) {
        MainUserModel user = mainUserModelRepository.findByEmail(email).orElse(null);

        if(user == null) {return 400;}


        try{

            transaction.setDate(LocalDate.now());
            user.addTransaction(transaction);

            transactionRepository.save(transaction);

            return 201;
        } catch(Exception e){
            return 400;
        }



    }


    public BigDecimal getTotalExpense(String email) {

        List<Transaction> transactions = transactionRepository.findByUserEmail(email);

        double totalExpense = 0;

        for(Transaction transaction : transactions){
            totalExpense += transaction.getAmount().doubleValue();
        }

        return BigDecimal.valueOf(totalExpense);
    }
}
