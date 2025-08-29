package com.StudentNotification.Service;

import com.StudentNotification.Event.StudentEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class StudentEventProducer {

    private final KafkaTemplate<String,StudentEvent>  kafkaTemplate;

    public StudentEventProducer(KafkaTemplate<String,StudentEvent> kafkaTemplate){
        this.kafkaTemplate=kafkaTemplate;
    }

    public  void sendEvent(StudentEvent event){
        kafkaTemplate.send("student -event ", event);
        System.out.println("product Event :" +event);
    }

}
