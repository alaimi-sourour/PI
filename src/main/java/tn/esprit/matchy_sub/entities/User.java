package tn.esprit.matchy_sub.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@EqualsAndHashCode
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false)
    private String email;
    private String password; // À encoder avec BCrypt
    private String firstName;
    private String lastName;

    @Enumerated(EnumType.STRING)
    private UserType user;
    // Relation avec les souscriptions (Historique)
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Subscription> subscriptions;


    // Optionnel : Helper pour obtenir la souscription active
    public Subscription getActiveSubscription() {
        return subscriptions.stream()
                .filter(s -> s.getStatus() == SubscriptionStatus.ACTIVE)
                .findFirst()
                .orElse(null);


    }
}
