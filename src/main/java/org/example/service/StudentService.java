package org.example.service;

import org.example.Student;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    List<Student> students = new ArrayList<>();

    public List<Student> getAllStudents() {

        students.add(new Student("aditya", 22, 89.2));
        students.add(new Student("moksha", 23, 79.2));
        students.add(new Student("ghanender", 24, 92.8));
        return students;
    }

    public Student studentRecordByRollNo(int rollNo) {
        for (Student stu : students) {
            if (rollNo == stu.getRollNo()) {
                return stu;
            }        }
         throw new ResponseStatusException(
            HttpStatus.NOT_FOUND,
                 "NO SUCH STUDENT FOUND");

    }

    public void addStudent( Student stud){
        students.add(stud);
    }
}


