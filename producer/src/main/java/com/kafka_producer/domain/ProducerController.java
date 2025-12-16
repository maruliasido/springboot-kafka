package com.kafka_producer.domain;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/producer")
public class ProducerController {

    private static final String TOPIC = "simple-topic";

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @PostMapping("/send")
    public Map<String, String> sendMessage(@RequestBody Map<String, String> request) {
        kafkaTemplate.send(TOPIC, request.get("message"));
        Map<String, String> response = new HashMap<>();
        response.put("messageStatus", "sent");
        return response;
    }

    @PostMapping("/test")
    public Map<String, String>  sendMessageTest(@RequestBody Map<String, String> request) {
        Map<String, String> response = new HashMap<>();
        response.put("status", "OK");
        return response;
    }
}