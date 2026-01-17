package com.payments.Razorpay.service;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    @Value("${razorpay.api.key}")
    private String key;

    @Value("${razorpay.api.secret}")
    private String secret;

    public String createOrder(double amount, String currency, String receiptId) throws RazorpayException {
        RazorpayClient client = new RazorpayClient(key, secret);
        JSONObject request = new JSONObject();
        request.put("amount", amount * 100);
        request.put("currency", currency);
        request.put("receipt", receiptId);

        //Creating Order
        Order order = client.orders.create(request);
        return order.toString();
    }

}
