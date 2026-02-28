package com.isaactreinos.api.service;

import com.isaactreinos.api.model.Payment;
import com.isaactreinos.api.model.PaymentStatus;
import com.isaactreinos.api.model.Subscription;
import com.isaactreinos.api.repository.PaymentRepository;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final SubscriptionService subscriptionService;

    @Value("${stripe.api-key}")
    private String stripeApiKey;

    public Payment createPaymentIntent(Subscription subscription) throws StripeException {
        Stripe.apiKey = stripeApiKey;
        
        Map<String, Object> params = new HashMap<>();
        params.put("amount", (long) (subscription.getMonthlyFee() * 100)); // Stripe usa centavos
        params.put("currency", "eur");
        params.put("description", "Subscription: " + subscription.getClassEntity().getName());
        
        PaymentIntent intent = PaymentIntent.create(params);
        
        Payment payment = Payment.builder()
                .subscription(subscription)
                .amount(subscription.getMonthlyFee())
                .status(PaymentStatus.PENDING)
                .stripePaymentIntentId(intent.getId())
                .build();
        
        return paymentRepository.save(payment);
    }

    public Payment completePayment(String paymentIntentId) {
        Payment payment = paymentRepository.findByStripePaymentIntentId(paymentIntentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
        
        payment.setStatus(PaymentStatus.COMPLETED);
        payment.setCompletedAt(LocalDateTime.now());
        
        // Mark subscription as paid
        subscriptionService.markAsPaid(payment.getSubscription().getId());
        
        return paymentRepository.save(payment);
    }

    public Payment failPayment(String paymentIntentId) {
        Payment payment = paymentRepository.findByStripePaymentIntentId(paymentIntentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
        
        payment.setStatus(PaymentStatus.FAILED);
        return paymentRepository.save(payment);
    }

    public Payment refundPayment(Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
        
        payment.setStatus(PaymentStatus.REFUNDED);
        return paymentRepository.save(payment);
    }

}
