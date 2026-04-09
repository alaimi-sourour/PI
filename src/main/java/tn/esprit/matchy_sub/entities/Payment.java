package tn.esprit.matchy_sub.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@EqualsAndHashCode
@Builder
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Subscription subscription;
    private Double amount;
    private String currency;

    @Enumerated(EnumType.STRING)
    private PaymentMethod method; // CARD, PAYPAL

    @Enumerated(EnumType.STRING)
    private PaymentStatus status; // COMPLETED, FAILED, PENDING

    private LocalDateTime transactionDate;

    // For audit (Don't store full card numbers for security!)
    private String lastFourDigits;
    private String cardholderName;
}
