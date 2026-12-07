package org.example.paymentservice_oct2026evening.controllers;

import org.example.paymentservice_oct2026evening.dtos.GeneratePaymentLinkRequestDto;
import org.example.paymentservice_oct2026evening.services.IPaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private IPaymentService paymentService;

    @PostMapping
    public String generatePaymentLink(@RequestBody GeneratePaymentLinkRequestDto generatePaymentLinkRequestDto) {
      return paymentService.getPaymentLink(generatePaymentLinkRequestDto.getAmount(),
              generatePaymentLinkRequestDto.getOrderId(),
              generatePaymentLinkRequestDto.getPhoneNumber(),
              generatePaymentLinkRequestDto.getName(),
              generatePaymentLinkRequestDto.getEmail());
    }
}
