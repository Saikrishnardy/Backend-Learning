package com.sai.spring_jdbc;

import com.sai.spring_jdbc.model.Student;
import com.sai.spring_jdbc.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class SpringJdbcApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringJdbcApplication.class, args);
		Student s1=context.getBean(Student.class);
		s1.setAge(22);
		s1.setName("Sai");
		s1.setId(17);
		s1.setEmail("sai1@gmail.com");

		StudentService studentService = context.getBean(StudentService.class);
		studentService.addStudent(s1);
		studentService.updateStudent(s1);
		List<Student> list=studentService.getStudents();


		for(Student student:list){
			System.out.println(
					student.getId()+" "+student.getName()+" "+student.getAge()+" "+student.getEmail()
			);
		}



	}

}
