package org.example.controller;

import org.example.Student;
import org.springframework.web.bind.annotation.*;

import org.example.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {

   @GetMapping("/student")
        public List<Student>  stu(){
         return studentService.getAllStudents();
        }
        private final StudentService studentService;

   public StudentController( StudentService studentService){
        this.studentService = studentService;
    }



    @GetMapping("/student/{rollNo}")
        public Student recordByRoll(@PathVariable int rollNo){
        return studentService.studentRecordByRollNo(rollNo);
    }


    @PostMapping("/addStudent")
       public void addStudent(@RequestBody Student stud){
           studentService.addStudent(stud);
    }
}
