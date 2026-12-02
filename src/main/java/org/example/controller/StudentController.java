package org.example.controller;

import org.example.Student;
import org.example.dto.StudentUpdateRequests;
import org.springframework.web.bind.annotation.*;

import org.example.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {

    private final StudentService studentService;

   public StudentController( StudentService studentService){
        this.studentService = studentService;
    }

     @GetMapping("allStudents")
       public List<Student> AllStudents(){
       return studentService.getAllStudents();
     }

    @GetMapping("/studentById/{rollNo}")
        public Student recordByRoll(@PathVariable int rollNo){
        return studentService.StudentRecordByRollNo(rollNo);
    }
    
    @GetMapping("/studentByName/{name}")
        public Student studentByName(@PathVariable String name) {return studentService.StudentByName(name);}

    @PostMapping("/addStudent")
       public void insertStudent(@RequestBody Student stud){
           studentService.addStudent(stud);
    }

    @DeleteMapping("delById/{rollNo}")
       public void deleteById(@PathVariable int rollNo) { studentService.delStudentById(rollNo); }

    @DeleteMapping("delByName/{name}")
        public void deleteByName(@PathVariable String name) {  studentService.delStudentByName(name);
    }
    @PutMapping( "updateRecords/{rollNo}")
    public Student updateRecords(@PathVariable int rollNo, @RequestBody StudentUpdateRequests ChangedName){
         return studentService.updateStudent(rollNo, ChangedName );
       }

    @PatchMapping("updateStudent/{rollNo}")
         public Student updateStudent(@PathVariable int rollNo, @RequestBody StudentUpdateRequests name){
       return studentService.updateDetails( rollNo, name);
    }
}

