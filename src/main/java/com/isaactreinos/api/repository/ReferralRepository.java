package com.isaactreinos.api.repository;

import com.isaactreinos.api.model.Referral;
import com.isaactreinos.api.model.ReferralStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReferralRepository extends JpaRepository<Referral, Long> {
    List<Referral> findByReferrerIdAndStatus(Long referrerId, ReferralStatus status);
    List<Referral> findByReferrerId(Long referrerId);
}
