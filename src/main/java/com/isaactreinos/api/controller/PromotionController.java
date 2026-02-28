package com.isaactreinos.api.controller;

import com.isaactreinos.api.model.Promotion;
import com.isaactreinos.api.service.PromotionService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/promotions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class PromotionController {

    private final PromotionService promotionService;

    @GetMapping("/active")
    public ResponseEntity<List<Promotion>> getActivePromotions() {
        List<Promotion> promotions = promotionService.getActivePromotions();
        return ResponseEntity.ok(promotions);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Promotion> createPromotion(@RequestBody CreatePromotionRequest request) {
        Promotion promotion = promotionService.createPromotion(
                request.getTitle(),
                request.getDescription(),
                request.getImageUrl(),
                request.getStartDate(),
                request.getEndDate()
        );
        return ResponseEntity.ok(promotion);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Promotion> updatePromotion(
            @PathVariable Long id,
            @RequestBody CreatePromotionRequest request) {
        Promotion promotion = promotionService.updatePromotion(
                id,
                request.getTitle(),
                request.getDescription(),
                request.getImageUrl(),
                request.getStartDate(),
                request.getEndDate()
        );
        return ResponseEntity.ok(promotion);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deletePromotion(@PathVariable Long id) {
        promotionService.deletePromotion(id);
        return ResponseEntity.noContent().build();
    }

    @Data
    public static class CreatePromotionRequest {
        private String title;
        private String description;
        private String imageUrl;
        private LocalDateTime startDate;
        private LocalDateTime endDate;
    }

}
