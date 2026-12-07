package org.example.paymentservice_oct2026evening.paymentgateways;

public interface IPaymentGateway {
    String getPaymentLink(Long amount, String orderId, String phoneNumber, String name, String email);
}
