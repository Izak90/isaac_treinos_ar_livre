package com.isaactreinos.api.controller;

import com.isaactreinos.api.model.Payment;
import com.isaactreinos.api.service.PaymentService;
import com.isaactreinos.api.service.SubscriptionService;
import com.stripe.exception.StripeException;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class PaymentController {

    private final PaymentService paymentService;
    private final SubscriptionService subscriptionService;

    @PostMapping("/create-intent")
    public ResponseEntity<Payment> createPaymentIntent(@RequestParam Long subscriptionId) throws StripeException {
        var subscription = subscriptionService.getStudentSubscriptions(subscriptionId).get(0);
        Payment payment = paymentService.createPaymentIntent(subscription);
        return ResponseEntity.ok(payment);
    }

    @PostMapping("/confirm")
    public ResponseEntity<Payment> confirmPayment(@RequestBody PaymentConfirmRequest request) {
        Payment payment = paymentService.completePayment(request.getPaymentIntentId());
        return ResponseEntity.ok(payment);
    }

    @PostMapping("/refund/{paymentId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Payment> refundPayment(@PathVariable Long paymentId) {
        Payment payment = paymentService.refundPayment(paymentId);
        return ResponseEntity.ok(payment);
    }

    @Data
    public static class PaymentConfirmRequest {
        private String paymentIntentId;
    }

}
