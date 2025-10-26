package com.example;


import com.example.entity.Address;
import com.example.entity.Student;
import com.example.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MappingApplication implements CommandLineRunner {
    public static void main(String[] args) {
        SpringApplication.run(MappingApplication.class, args);
    }


    @Autowired
    StudentRepo studentRepo;

    @Override
    public void run(String[] args) throws Exception {

        Address add1 = new Address("99A","First Street", "Chennai1", "600111");

        Student stu1 = new Student("Ganesh", "Physics","ganesh@gmail.com",add1);

    }
}