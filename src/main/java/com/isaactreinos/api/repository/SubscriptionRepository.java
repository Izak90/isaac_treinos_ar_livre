package com.isaactreinos.api.repository;

import com.isaactreinos.api.model.Subscription;
import com.isaactreinos.api.model.SubscriptionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
    List<Subscription> findByStudentIdAndActiveTrue(Long studentId);
    List<Subscription> findByClassEntityIdAndActiveTrue(Long classId);
    List<Subscription> findByIsPaidFalseAndActiveTrue();
    Optional<Subscription> findByStudentIdAndClassEntityId(Long studentId, Long classId);
}
