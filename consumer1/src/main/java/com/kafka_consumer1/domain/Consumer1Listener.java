package com.kafka_consumer1.domain;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class Consumer1Listener {

    private static final Logger logger = LoggerFactory.getLogger(Consumer1Listener.class);

    @KafkaListener(topics = "simple-topic", groupId = "group1")
    public void consume(String message) {
        logger.info("Consumer1 received message: {}", message);
    }
}