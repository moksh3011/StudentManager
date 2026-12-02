package org.example.service;

import org.example.Student;
import org.example.StudentRepository;
import org.example.dto.StudentUpdateRequests;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class StudentService {

    private final StudentRepository SER;

    public StudentService(StudentRepository SER){
        this.SER = SER;
    }


    public List<Student> getAllStudents() {
        return SER.findAll();
    }

    public Student StudentRecordByRollNo(int rollNo) {
        return SER.findById(rollNo)
                .orElseThrow(() ->
         new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "NO SUCH STUDENT FOUND"));
    }

    public Student StudentByName(String name){
       return SER.findByNameIgnoreCase(name)
               .orElseThrow(()->
                       new ResponseStatusException(HttpStatus.NOT_FOUND,
                               "NO SUCH STUDENT FOUND"));

    }

    public void addStudent( Student stud){
        SER.save(stud);
    }

    public void delStudentById(int rollNo){
        SER.deleteById(rollNo);

    }

    public void delStudentByName(String name){ SER.deleteByNameIgnoreCase(name);}

    public Student updateStudent(int rollNo, StudentUpdateRequests changedStu){
       var user = SER.findById(rollNo)
               .orElseThrow(() ->
                  new ResponseStatusException(HttpStatus.NOT_FOUND, "NO SUCH STUDENT FOUND"));
       user.setName(changedStu.getName());
       user.setMarks(changedStu.getMarks());
       SER.save(user);
       return user;
      }

      public Student updateDetails(int rollNo, StudentUpdateRequests changedDetails){
        var user = SER.findById(rollNo)
                .orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "NO SUCH STUDENT FOUND"));
        if(changedDetails.getName() != null){
            user.setName(changedDetails.getName());
        }
        if(changedDetails.getMarks() != null){
        user.setMarks((changedDetails.getMarks()));}
        return user;

      }
}


