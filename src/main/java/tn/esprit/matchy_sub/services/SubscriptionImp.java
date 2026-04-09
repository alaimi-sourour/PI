package tn.esprit.matchy_sub.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.matchy_sub.entities.Subscription;
import tn.esprit.matchy_sub.entities.SubscriptionStatus;
import tn.esprit.matchy_sub.repositories.SubscriptionRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class SubscriptionImp implements ISubscription{
    public final SubscriptionRepository subscriptionRepository;

    @Override
    public Subscription createSubscription(Subscription subscription) {
        // Initialisation des dates
        subscription.setStartDate(LocalDateTime.now());

        // Par défaut +1 mois si non précisé
        if (subscription.getEndDate() == null) {
            subscription.setEndDate(LocalDateTime.now().plusMonths(1));
        }

        // Utilisation de votre statut : ACTIVE
        subscription.setStatus(SubscriptionStatus.ACTIVE);

        return subscriptionRepository.save(subscription);
    }
    @Override
    public Subscription updateSubscription(Long id, Subscription subscription) {
        if (!subscriptionRepository.existsById(id)) {
            throw new RuntimeException("Modification impossible : ID introuvable");
        }
        subscription.setId(id);
        return subscriptionRepository.save(subscription);
    }
    @Override
    public Subscription findById(Long id) {
        return subscriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Souscription " + id + " non trouvée"));
    }
    @Override
    public List<Subscription> findAll() {
        return subscriptionRepository.findAll();
    }
    @Override
    public void deleteSubscription(Long id) {
        subscriptionRepository.deleteById(id);
    }
}


