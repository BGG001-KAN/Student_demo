package com.example.demo.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    public String welcome(){
        return "Welcome guru";
    }

    public List<Student> displayDetails(){
    return studentRepository.findAll();
    }

    public String addNewStudent(Student student) {
      String emailaddress = student.getEmailaddress();
     List<Student> obj =  displayDetails();
      int i=0;
      while(i<obj.size()){
          if(emailaddress.equals(obj.get(i).getEmailaddress())){
            throw new IllegalStateException("email address is taken please use a new one");
          }
          i++;
      }
      studentRepository.save(student);
      return "student is added to database";
    }
}
