package com.isaactreinos.api.service;

import com.isaactreinos.api.model.Promotion;
import com.isaactreinos.api.repository.PromotionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PromotionService {

    private final PromotionRepository promotionRepository;

    public Promotion createPromotion(String title, String description, String imageUrl,
                                     LocalDateTime startDate, LocalDateTime endDate) {
        Promotion promotion = Promotion.builder()
                .title(title)
                .description(description)
                .imageUrl(imageUrl)
                .startDate(startDate)
                .endDate(endDate)
                .active(true)
                .build();
        
        return promotionRepository.save(promotion);
    }

    public List<Promotion> getActivePromotions() {
        LocalDateTime now = LocalDateTime.now();
        return promotionRepository.findByActiveTrueAndStartDateLessThanEqualAndEndDateGreaterThanEqual(now, now);
    }

    public Promotion updatePromotion(Long promotionId, String title, String description, String imageUrl,
                                     LocalDateTime startDate, LocalDateTime endDate) {
        Promotion promotion = promotionRepository.findById(promotionId)
                .orElseThrow(() -> new RuntimeException("Promotion not found"));
        
        promotion.setTitle(title);
        promotion.setDescription(description);
        promotion.setImageUrl(imageUrl);
        promotion.setStartDate(startDate);
        promotion.setEndDate(endDate);
        
        return promotionRepository.save(promotion);
    }

    public void deletePromotion(Long promotionId) {
        Promotion promotion = promotionRepository.findById(promotionId)
                .orElseThrow(() -> new RuntimeException("Promotion not found"));
        promotion.setActive(false);
        promotionRepository.save(promotion);
    }

}
