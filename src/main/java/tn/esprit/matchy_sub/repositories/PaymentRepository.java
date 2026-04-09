package tn.esprit.matchy_sub.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.matchy_sub.entities.Payment;

public interface PaymentRepository extends JpaRepository<Payment,Long> {
}
