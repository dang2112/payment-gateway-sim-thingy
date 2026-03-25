package dang2112.paymentsim.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String userId;
    private Double amount;

    @Enumerated(EnumType.STRING)
    private TransactionStatus status;

    private String idempotencyKey;

    private LocalDateTime createdAt;
}