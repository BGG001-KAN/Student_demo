package com.example.demo.student;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.Period;

@Entity
@Table
public class Student {
    @Id
    @SequenceGenerator(
            name = "student_sequence",
            sequenceName = "student_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "student_sequence"
    )
    private  int id;
    private String name;
    private int Standred;
    @Transient
    private int age;

    private LocalDate dateOfBirth;
    private String emailaddress;

   public Student(){}

    public Student(int id,String name, int standred, LocalDate dateOfBirth, String emailaddress) {
        this.name = name;
        Standred = standred;
        this.dateOfBirth = dateOfBirth;
        this.emailaddress = emailaddress;
    }
    public Student(String name, int standred, LocalDate dateOfBirth, String emailaddress) {
        this.name = name;
        this.Standred = standred;
        this.dateOfBirth = dateOfBirth;
        this.emailaddress = emailaddress;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStandred() {
        return Standred;
    }

    public void setStandred(int standred) {
        Standred = standred;
    }

    public int getAge() {
        return Period.between(dateOfBirth, LocalDate.now()).getYears();
    }

    public void setAge(int age) {
        this.age = age;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getEmailaddress() {
        return emailaddress;
    }

    public void setEmailaddress(String emailaddress) {
        this.emailaddress = emailaddress;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
