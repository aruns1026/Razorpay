package com.payments.Razorpay.controller;

import com.payments.Razorpay.service.PaymentService;
import com.razorpay.RazorpayException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/order")
    public String createOrder(@RequestParam double amount, @RequestParam String currency) {
        try {
            return paymentService.createOrder(amount, currency, "rec_1");
        } catch (RazorpayException e) {
            throw new RuntimeException(e);
        }
    }

}
