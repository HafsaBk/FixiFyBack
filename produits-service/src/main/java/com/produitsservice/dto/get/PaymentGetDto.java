package com.produitsservice.dto.get;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentGetDto {
    private Long idPayment;
    private Double amount;
    private String status;
    private Long orderId;
}
