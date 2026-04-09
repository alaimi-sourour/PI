package tn.esprit.matchy_sub.services;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.matchy_sub.entities.Payment;
import tn.esprit.matchy_sub.entities.PaymentStatus;
import tn.esprit.matchy_sub.entities.Subscription;
import tn.esprit.matchy_sub.entities.SubscriptionStatus;
import tn.esprit.matchy_sub.repositories.PaymentRepository;
import tn.esprit.matchy_sub.repositories.SubscriptionRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class PaymentImp implements IPayment {
    public final PaymentRepository paymentRepository;
    public final SubscriptionRepository subscriptionRepository;
    @Override
    @Transactional
    public Payment create(Payment payment) {
        // 1. Initialisation automatique des données de transaction
        payment.setTransactionDate(LocalDateTime.now());
        payment.setStatus(PaymentStatus.COMPLETED); // On simule un succès immédiat

        Payment savedPayment = paymentRepository.save(payment);
        // 2. ✅ LOGIQUE MÉTIER : Activer la souscription liée au paiement
        if (payment.getSubscription() != null) {
            Subscription sub = payment.getSubscription();
            sub.setStatus(SubscriptionStatus.ACTIVE);
            subscriptionRepository.save(sub);
        }
        return savedPayment;
    }
    @Override
    public Payment update(Long id, Payment payment) {
        if (!paymentRepository.existsById(id)) {
            throw new RuntimeException("Paiement " + id + " inexistant");
        }
        payment.setId(id); // On s'assure de mettre à jour le bon enregistrement
        return paymentRepository.save(payment);
    }
    @Override
    public Payment getById(Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paiement non trouvé : " + id));
    }
    @Override
    public List<Payment> getAll() {
        return paymentRepository.findAll();
    }
    @Override
    public void delete(Long id) {
        if (!paymentRepository.existsById(id)) {
            throw new RuntimeException("Impossible de supprimer : ID inconnu");
        }
        paymentRepository.deleteById(id);
    }

}