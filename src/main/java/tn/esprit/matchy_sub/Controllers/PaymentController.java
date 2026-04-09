package tn.esprit.matchy_sub.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.matchy_sub.entities.Payment;
import tn.esprit.matchy_sub.services.PaymentImp;

import java.util.List;

@RestController
@RequestMapping("payment")
@AllArgsConstructor
@CrossOrigin("*")
public class PaymentController {
    public final PaymentImp paymentImp;

    @PostMapping
    public Payment create(@RequestBody Payment payment) {
        return paymentImp.create(payment);
    }

    @GetMapping
    public List<Payment> getAll() {
        return paymentImp.getAll();
    }

    @GetMapping("/{id}")
    public Payment getById(@PathVariable Long id) {
        return paymentImp.getById(id);
    }

    @PutMapping("/{id}")
    public Payment update(@PathVariable Long id, @RequestBody Payment payment) {
        return paymentImp.update(id, payment);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        paymentImp.delete(id);
    }
}
