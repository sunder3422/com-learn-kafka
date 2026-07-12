package com.learn.kafka.demo.controller;


import com.learn.kafka.demo.publisher.KafkaPublisher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
@RequestMapping
public class KafkaController {

    private final KafkaPublisher publisher;

    public KafkaController(KafkaPublisher publisher) {
        this.publisher = publisher;
    }

    @PostMapping("/send")
    public ResponseEntity<String> publishEvent(@RequestParam String event){
        Random random = new Random();
        int randomNum = 100 + random.nextInt(10000 - 100 + 1);
    publisher.sendEvent(randomNum+event);
    return ResponseEntity.ok("Event published successfully");
    }
}
