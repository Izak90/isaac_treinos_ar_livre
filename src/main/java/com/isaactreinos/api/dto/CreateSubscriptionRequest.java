package com.isaactreinos.api.dto;

import com.isaactreinos.api.model.SubscriptionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateSubscriptionRequest {
    private Long classId;
    private SubscriptionType type;
    private Double monthlyFee;
    private LocalDateTime subscriptionStartDate;
    private LocalDateTime subscriptionEndDate;
}
