package com.rahul.SpringJdbcExample;

import com.rahul.SpringJdbcExample.model.Student;
import com.rahul.SpringJdbcExample.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class SpringJdbcExampleApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(SpringJdbcExampleApplication.class, args);
		Student student = context.getBean(Student.class);
		student.setRollNo(1306079);
		student.setName("Rahul");
		student.setMarks(20);

		StudentService studentService = context.getBean(StudentService.class);
		studentService.addStudent(student);

		List<Student> students = studentService.getStudents();
		System.out.println(students);

	}

}
