package com.isaactreinos.api.controller;

import com.isaactreinos.api.dto.SubscriptionDTO;
import com.isaactreinos.api.dto.CreateSubscriptionRequest;
import com.isaactreinos.api.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/subscriptions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @PostMapping
    public ResponseEntity<SubscriptionDTO> createSubscription(
            @RequestBody CreateSubscriptionRequest request,
            Principal principal) {
        // Extract userId from principal
        // This is simplified - you'd need to get the actual userId
        Long studentId = 1L; // This should come from the authenticated user
        var subscription = subscriptionService.createSubscription(studentId, request);
        return ResponseEntity.ok(subscriptionService.convertToDTO(subscription));
    }

    @GetMapping("/my-subscriptions")
    public ResponseEntity<List<SubscriptionDTO>> getMySubscriptions(Principal principal) {
        Long studentId = 1L; // This should come from the authenticated user
        List<SubscriptionDTO> subscriptions = subscriptionService.getStudentSubscriptions(studentId)
                .stream()
                .map(subscriptionService::convertToDTO)
                .toList();
        return ResponseEntity.ok(subscriptions);
    }

    @GetMapping("/class/{classId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<SubscriptionDTO>> getClassSubscriptions(@PathVariable Long classId) {
        List<SubscriptionDTO> subscriptions = subscriptionService.getClassSubscriptions(classId)
                .stream()
                .map(subscriptionService::convertToDTO)
                .toList();
        return ResponseEntity.ok(subscriptions);
    }

    @GetMapping("/unpaid")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<SubscriptionDTO>> getUnpaidSubscriptions() {
        List<SubscriptionDTO> subscriptions = subscriptionService.getUnpaidSubscriptions()
                .stream()
                .map(subscriptionService::convertToDTO)
                .toList();
        return ResponseEntity.ok(subscriptions);
    }

    @PutMapping("/{id}/mark-paid")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SubscriptionDTO> markAsPaid(@PathVariable Long id) {
        var subscription = subscriptionService.markAsPaid(id);
        return ResponseEntity.ok(subscriptionService.convertToDTO(subscription));
    }

}
