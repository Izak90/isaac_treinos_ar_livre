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
public class SubscriptionDTO {
    private Long id;
    private Long studentId;
    private String studentName;
    private Long classId;
    private String className;
    private SubscriptionType type;
    private Double monthlyFee;
    private Boolean isPaid;
    private LocalDateTime subscriptionStartDate;
    private LocalDateTime subscriptionEndDate;
    private LocalDateTime lastPaymentDate;
}
