package com.isaactreinos.api.controller;

import com.isaactreinos.api.model.Referral;
import com.isaactreinos.api.service.ReferralService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/referrals")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class ReferralController {

    private final ReferralService referralService;

    @PostMapping
    public ResponseEntity<Referral> createReferral(
            @RequestParam Long referrerId,
            @RequestBody CreateReferralRequest request) {
        Referral referral = referralService.createReferral(
                referrerId,
                request.getInviteeEmail(),
                request.getInviteeName()
        );
        return ResponseEntity.ok(referral);
    }

    @PutMapping("/{id}/accept")
    public ResponseEntity<Referral> acceptReferral(@PathVariable Long id) {
        Referral referral = referralService.acceptReferral(id);
        return ResponseEntity.ok(referral);
    }

    @PutMapping("/{id}/decline")
    public ResponseEntity<Referral> declineReferral(@PathVariable Long id) {
        Referral referral = referralService.declineReferral(id);
        return ResponseEntity.ok(referral);
    }

    @GetMapping
    public ResponseEntity<List<Referral>> getReferrals(@RequestParam Long studentId) {
        List<Referral> referrals = referralService.getReferralsByStudent(studentId);
        return ResponseEntity.ok(referrals);
    }

    @GetMapping("/pending")
    public ResponseEntity<List<Referral>> getPendingReferrals(@RequestParam Long studentId) {
        List<Referral> referrals = referralService.getPendingReferrals(studentId);
        return ResponseEntity.ok(referrals);
    }

    @GetMapping("/accepted")
    public ResponseEntity<List<Referral>> getAcceptedReferrals(@RequestParam Long studentId) {
        List<Referral> referrals = referralService.getAcceptedReferrals(studentId);
        return ResponseEntity.ok(referrals);
    }

    @Data
    public static class CreateReferralRequest {
        private String inviteeEmail;
        private String inviteeName;
    }

}
