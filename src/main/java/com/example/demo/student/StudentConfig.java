package com.example.demo.student;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.List;

@Configuration
public class StudentConfig {

    @Bean
    CommandLineRunner commandLineRunner (StudentRepository studentRepository){
        return args -> {
        Student bharath = new Student("Bharath",9,LocalDate.of(1996,4,10),"Bharath@something.com");
        Student Rafi = new Student("Rafi",9,LocalDate.of(1996,4,10),"Rafi@gmail.com");
            studentRepository.saveAll(
                    List.of(bharath,Rafi));
        };
    }
}
