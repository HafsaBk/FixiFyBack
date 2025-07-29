package com.produitsservice.transformer;

import com.produitsservice.dto.get.PaymentGetDto;
import com.produitsservice.dto.post.PaymentPostDto;
import com.produitsservice.entity.Payment;

public class PaymentTransformer extends AbstractTransformer<PaymentPostDto, PaymentGetDto, Payment> {

    @Override
    public Payment transformPostDTOToEntity(PaymentPostDto dto) {
        if (dto == null) return null;
        return Payment.builder()
                .amount(dto.getAmount())
                .status(dto.getStatus())
                .orderId(dto.getOrderId())
                .build();
    }

    @Override
    public PaymentGetDto transformEntityToDTO(Payment entity) {
        if (entity == null) return null;
        return PaymentGetDto.builder()
                .idPayment(entity.getIdPayment())
                .amount(entity.getAmount())
                .status(entity.getStatus())
                .orderId(entity.getOrderId())
                .build();
    }

    @Override
    public Payment transformPutDTOToEntity(PaymentGetDto dto) {
        if (dto == null) return null;
        return Payment.builder()
                .idPayment(dto.getIdPayment())
                .amount(dto.getAmount())
                .status(dto.getStatus())
                .orderId(dto.getOrderId())
                .build();
    }
}