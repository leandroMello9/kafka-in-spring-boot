package com.kafka.poc.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class PaymentConsumer {
    
    @KafkaListener(topics = "payments", groupId = "payment_group")
    public void listen(String message) {
        System.out.println("✅ Received payment message: " + message);
    }
}
