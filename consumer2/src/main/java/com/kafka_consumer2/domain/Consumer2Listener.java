package com.kafka_consumer2.domain;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class Consumer2Listener {

    private static final Logger logger = LoggerFactory.getLogger(Consumer2Listener.class);

    @KafkaListener(topics = "simple-topic", groupId = "group2")
    public void consume(String message) {
        logger.info("Consumer2 received message: {}", message);
    }
}