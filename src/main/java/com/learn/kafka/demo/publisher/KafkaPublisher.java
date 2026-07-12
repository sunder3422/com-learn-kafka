package com.learn.kafka.demo.publisher;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.concurrent.CompletableFuture;
@Slf4j
@Service
public class KafkaPublisher {

    private final KafkaTemplate<String,Object> kafkaTemplate;

    public KafkaPublisher(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendEvent(String data)
    {
        Random random = new Random();
//        int randomNum = 1 + random.nextInt(3 - 1 + 1);
//        CompletableFuture<SendResult<String, Object>> future =kafkaTemplate.send("my-topic",randomNum,null,data);
        CompletableFuture<SendResult<String, Object>> future =kafkaTemplate.send("my-topic",data);
        future.whenComplete((result,ex)->{
            log.info("Event sent → topic=[{}] partition=[{}] offset=[{}] message=[{}]",
                    result.getRecordMetadata().topic(),
                    result.getRecordMetadata().partition(),
                    result.getRecordMetadata().offset(),
                    data);
        });
    }
}
