package com.isaactreinos.api.service;

import com.isaactreinos.api.model.Referral;
import com.isaactreinos.api.model.ReferralStatus;
import com.isaactreinos.api.model.User;
import com.isaactreinos.api.repository.ReferralRepository;
import com.isaactreinos.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReferralService {

    private final ReferralRepository referralRepository;
    private final UserRepository userRepository;

    public Referral createReferral(Long referrerId, String inviteeEmail, String inviteeName) {
        User referrer = userRepository.findById(referrerId)
                .orElseThrow(() -> new RuntimeException("Referrer not found"));
        
        Referral referral = Referral.builder()
                .referrer(referrer)
                .inviteeEmail(inviteeEmail)
                .inviteeName(inviteeName)
                .status(ReferralStatus.PENDING)
                .build();
        
        return referralRepository.save(referral);
    }

    public Referral acceptReferral(Long referralId) {
        Referral referral = referralRepository.findById(referralId)
                .orElseThrow(() -> new RuntimeException("Referral not found"));
        
        referral.setStatus(ReferralStatus.ACCEPTED);
        return referralRepository.save(referral);
    }

    public Referral declineReferral(Long referralId) {
        Referral referral = referralRepository.findById(referralId)
                .orElseThrow(() -> new RuntimeException("Referral not found"));
        
        referral.setStatus(ReferralStatus.DECLINED);
        return referralRepository.save(referral);
    }

    public List<Referral> getReferralsByStudent(Long studentId) {
        return referralRepository.findByReferrerId(studentId);
    }

    public List<Referral> getPendingReferrals(Long studentId) {
        return referralRepository.findByReferrerIdAndStatus(studentId, ReferralStatus.PENDING);
    }

    public List<Referral> getAcceptedReferrals(Long studentId) {
        return referralRepository.findByReferrerIdAndStatus(studentId, ReferralStatus.ACCEPTED);
    }

}
