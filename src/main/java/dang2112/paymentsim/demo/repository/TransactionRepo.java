package dang2112.paymentsim.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import dang2112.paymentsim.demo.entity.Transaction;

import java.util.Optional;

public interface TransactionRepo 
        extends JpaRepository<Transaction, String> {

    Optional<Transaction> findByIdempotencyKey(String key);
}