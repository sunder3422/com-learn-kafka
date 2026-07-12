package com.learn.kafka.demo.subscriber;


import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

@Service
public class KafkaSubscriber {

    @KafkaListener(id = "consumer-1",topics = "my-topic",groupId = "my-topic-group")
    public void consume(String message,@Header(KafkaHeaders.RECEIVED_PARTITION) int partition)
    {
        System.out.println("Consumer1->Received Message:"+message+"on partition:"+partition);
    }

    @KafkaListener(id = "consumer-2",topics = "my-topic",groupId = "my-topic-group")
    public void consumeTwo(String message,@Header(KafkaHeaders.RECEIVED_PARTITION) int partition)
    {
        System.out.println("Consumer2->Received Message:"+message+"on partition:"+partition);
    }

    @KafkaListener(id = "consumer-3",topics = "my-topic",groupId = "my-topic-group")
    public void consumeThree(String message,@Header(KafkaHeaders.RECEIVED_PARTITION) int partition)
    {
        System.out.println("Consumer3->Received Message:"+message+"on partition:"+partition);
    }
}
