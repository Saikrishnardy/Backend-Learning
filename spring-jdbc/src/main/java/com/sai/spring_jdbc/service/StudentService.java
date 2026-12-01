package com.sai.spring_jdbc.service;

import com.sai.spring_jdbc.model.Student;
import com.sai.spring_jdbc.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class StudentService {

    private final StudentRepo studentRepo;

    public StudentService(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    public void addStudent(Student s1) {
        studentRepo.addStudent(s1);
    }

    public void updateStudent(Student s1) {
        studentRepo.updateStudent(s1);
    }

    public List<Student> getStudents() {
        return studentRepo.getStudents();
    }
}