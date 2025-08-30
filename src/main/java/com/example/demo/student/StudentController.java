package com.example.demo.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/Student")
public class StudentController {

    public final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
       this.studentService= studentService;
    }

    @GetMapping("/something")
    public String welcome(){
      return studentService.welcome();
    }

    @GetMapping("/Displaydetails")
    public List<Student> displayDetails(){
      return   studentService.displayDetails();
    }

    @PostMapping("/register")
    public String registerNewStudent(@RequestBody Student student){
        return   studentService.addNewStudent(student);
    }
}
