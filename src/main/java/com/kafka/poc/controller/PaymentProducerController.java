package com.kafka.poc.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kafka.poc.producer.PaymentProducer;

@RestController
@RequestMapping("/api/payments")
public class PaymentProducerController {
    
    public final PaymentProducer paymentProducer;

    public PaymentProducerController(PaymentProducer paymentProducer) {
        this.paymentProducer = paymentProducer;
    }

    @PostMapping
    public String sendPayment(@RequestBody String payment) {
        paymentProducer.sendPayment(payment);
        return "Payment message sent to Kafka topic " + payment;
    }
}
