package com.produitsservice.dto.post;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentPostDto {
    private Double amount;
    private String status;
    private Long orderId;
}
