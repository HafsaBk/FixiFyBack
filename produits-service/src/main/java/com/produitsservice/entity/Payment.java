package com.produitsservice.entity;

import lombok.*;
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Payment {
    private Long idPayment;
    private Double amount;
    private String status;
    private Long orderId;
}
