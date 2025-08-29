package com.StudentNotification.Service;

import com.StudentNotification.Event.StudentEvent;
import com.StudentNotification.Repository.StudentRepository;
import com.StudentNotification.StudentEntity.Student;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class StudentService {

    private  final StudentRepository repository;

    private final StudentEventProducer eventProducer;

    public StudentService(StudentRepository repository,StudentEventProducer eventProducer){
        this.repository=repository;
        this.eventProducer=eventProducer;
    }

    public  Student createStudent(Student student){
        Student saved=repository.save(student);
        eventProducer.sendEvent(new StudentEvent("CREATED ",saved));
        return saved;
    }

    public void updateStudent(String id, Student student) {
        student.setId(id);
        Student updated = repository.save(student);
        eventProducer.sendEvent(new StudentEvent("UPDATED", updated));
         updated.getId();
    }

    public void deleteStudent(String  id){
        repository.deleteById(id);
        eventProducer.sendEvent(new StudentEvent("DELETED" ,new Student(id,null,null)));

    }

    public List<Student> getAllStudents(){
        return repository.findAll();
    }

    public Student getById(String id){
        return  repository.findById(id).orElse(new Student());
    }
}




