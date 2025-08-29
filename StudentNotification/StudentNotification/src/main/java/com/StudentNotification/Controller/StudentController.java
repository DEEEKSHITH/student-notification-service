package com.StudentNotification.Controller;

import com.StudentNotification.Repository.StudentRepository;
import com.StudentNotification.Service.StudentEventProducer;
import com.StudentNotification.Service.StudentService;
import com.StudentNotification.StudentEntity.Student;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

   private final StudentService service;

   public StudentController(StudentService service){
       this.service=service;
   }

   @PostMapping("/createStudent")
   public Student create(@RequestBody Student student){
       return service.createStudent(student);
   }

   @PutMapping("/{id}")
   public void update(@PathVariable String id,@RequestBody Student student){
        service.updateStudent(id,student);
   }

   @DeleteMapping("/{id}")
    public void delete(@PathVariable String id){
        service.deleteStudent(id);
   }

    @GetMapping("/getAllStudents")
   public List<Student> getAll(){
       return service.getAllStudents();
   }


   public Student getById(String id){
       return  service.getById(id);
   }












}
