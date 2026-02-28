package com.isaactreinos.api.service;

import com.isaactreinos.api.dto.SubscriptionDTO;
import com.isaactreinos.api.dto.CreateSubscriptionRequest;
import com.isaactreinos.api.model.*;
import com.isaactreinos.api.repository.SubscriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final UserService userService;
    private final ClassService classService;

    public Subscription createSubscription(Long studentId, CreateSubscriptionRequest request) {
        User student = userService.getUserById(studentId);
        com.isaactreinos.api.model.Class classEntity = classService.getClassById(request.getClassId());

        // Check if student is already subscribed to this class
        subscriptionRepository.findByStudentIdAndClassEntityId(studentId, request.getClassId())
                .ifPresent(sub -> {
                    throw new RuntimeException("Student is already subscribed to this class");
                });

        Subscription subscription = Subscription.builder()
                .student(student)
                .classEntity(classEntity)
                .type(request.getType())
                .monthlyFee(request.getMonthlyFee())
                .subscriptionStartDate(request.getSubscriptionStartDate())
                .subscriptionEndDate(request.getSubscriptionEndDate())
                .isPaid(false)
                .active(true)
                .build();

        return subscriptionRepository.save(subscription);
    }

    public List<Subscription> getStudentSubscriptions(Long studentId) {
        return subscriptionRepository.findByStudentIdAndActiveTrue(studentId);
    }

    public List<Subscription> getClassSubscriptions(Long classId) {
        return subscriptionRepository.findByClassEntityIdAndActiveTrue(classId);
    }

    public List<Subscription> getUnpaidSubscriptions() {
        return subscriptionRepository.findByIsPaidFalseAndActiveTrue();
    }

    public Subscription markAsPaid(Long subscriptionId) {
        Subscription subscription = subscriptionRepository.findById(subscriptionId)
                .orElseThrow(() -> new RuntimeException("Subscription not found"));
        subscription.setIsPaid(true);
        return subscriptionRepository.save(subscription);
    }

    public SubscriptionDTO convertToDTO(Subscription subscription) {
        return SubscriptionDTO.builder()
                .id(subscription.getId())
                .studentId(subscription.getStudent().getId())
                .studentName(subscription.getStudent().getFullName())
                .classId(subscription.getClassEntity().getId())
                .className(subscription.getClassEntity().getName())
                .type(subscription.getType())
                .monthlyFee(subscription.getMonthlyFee())
                .isPaid(subscription.getIsPaid())
                .subscriptionStartDate(subscription.getSubscriptionStartDate())
                .subscriptionEndDate(subscription.getSubscriptionEndDate())
                .lastPaymentDate(subscription.getLastPaymentDate())
                .build();
    }

}
