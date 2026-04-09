package tn.esprit.matchy_sub.Controllers;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.matchy_sub.entities.Subscription;
import tn.esprit.matchy_sub.services.SubscriptionImp;

import java.util.List;

@RestController
@RequestMapping("/subscriptions")
@AllArgsConstructor
@CrossOrigin("*")
public class SubscriptionController {
    public final SubscriptionImp subscriptionService;

    @PostMapping
    public Subscription create(@RequestBody Subscription subscription) {
        return subscriptionService.createSubscription(subscription);
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Subscription getById(@PathVariable Long id) {
        return subscriptionService.findById(id);
    }

    // READ ALL
    @GetMapping
    public List<Subscription> getAll() {
        return subscriptionService.findAll();
    }

    // UPDATE → utilise updateSubscription()
    @PutMapping("/{id}")
    public Subscription update(@PathVariable Long id, @RequestBody Subscription subscription) {
        return subscriptionService.updateSubscription(id, subscription);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        subscriptionService.deleteSubscription(id);
    }
}
