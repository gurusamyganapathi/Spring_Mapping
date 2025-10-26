package com.example.service;

import com.example.entity.Student;
import com.example.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepo studentRepo;

    public Student addStudent(Student student) {
        return studentRepo.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    public Student getStudent(Long id) {
        return studentRepo.findById(id).orElse(null);
    }

    public String deleteStudent(Long id) {
        studentRepo.deleteById(id);
        return "student deleted successfully";
    }

    public Student updateStudent(Student student, Long id) {
        Student existingStudent = studentRepo.findById(id).orElse(null);
        if (existingStudent != null) {
            student.setStudentId(existingStudent.getStudentId());
            if (student.getName() == null) {
                student.setName(existingStudent.getName());
            }
            if (student.getDepartment() == null) {
                student.setDepartment(existingStudent.getDepartment());
            }
        }
        return studentRepo.save(student);
    }
}
