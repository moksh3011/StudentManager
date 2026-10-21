package org.example.controller;

import org.example.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {
    @GetMapping("/message")
        public String message(){
        return "spring student project working! ";
    }
   @GetMapping("/student")
        public Student student( ){
            Student s1 = new Student("Moksha", 21, 77.5);

        return s1;
        }

   @GetMapping("/stu")
        public List<Student>  stu(){

        List<Student> students = new ArrayList<>();
         students.add(new Student("aditya", 22, 89.2));
         students.add(new Student("meghba", 23, 79.2));
         students.add(new Student("ghanender", 24, 92.8));
         return students;
        }


}
