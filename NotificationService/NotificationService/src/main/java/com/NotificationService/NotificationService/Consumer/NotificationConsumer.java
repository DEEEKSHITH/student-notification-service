package com.NotificationService.NotificationService.Consumer;

import com.NotificationService.NotificationService.Event.StudentEvent;
import org.springframework.kafka.annotation.KafkaListener;

public class NotificationConsumer {

    @KafkaListener(topics = "student- events",groupId = "notification-group")
    public void  consume(StudentEvent event){
        System.out.println("NOtification Service Received : "+event.getEvntType()+" -> " +event.getData() );
    }
}
