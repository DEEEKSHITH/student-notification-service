package com.StudentNotification.Event;

import com.StudentNotification.StudentEntity.Student;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentEvent {
    private  String eventType;

    private Student data;
}
