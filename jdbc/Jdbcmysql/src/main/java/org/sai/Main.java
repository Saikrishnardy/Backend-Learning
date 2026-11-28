package org.sai;

import org.sai.Repo.StudentRepo;

public class Main {
    public static void main(String[] args) {
        StudentRepo studentRepo = new StudentRepo();
//        studentRepo.createStudent(new Student("pandu","pandu@mail.com",23));
//        studentRepo.UpdateStudent(new Student("si","si@mail.com",24),5);
//        studentRepo.deleteStudent();
//        studentRepo.getStudentById();
        studentRepo.getStudents();
    }
}
