package com.NotificationService.NotificationService.Event;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StudentEvent {

    private String evntType;
    private  Student data;

}
