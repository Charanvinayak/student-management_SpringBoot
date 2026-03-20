package com.sms.student_management;

import com.sms.student_management.model.Student;
import com.sms.student_management.service.StudentService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class StudentManagementApplication {

	public static void main(String[] args)
	{
		SpringApplication.run(StudentManagementApplication.class, args);
		System.out.println("Student Management Application Started");
		System.out.println("Vist : http://localhost:8080/api/students");
	}

	@Bean
	CommandLineRunner loadData(StudentService service){
		return args ->{

			service.addStudent(new Student(null, "Charan", 25 , 80 , "B"));
			service.addStudent(new Student(null, "Hari", 26 , 90 , "A"));
			service.addStudent(new Student(null, "Santhosh", 24 , 75 , "C"));

			System.out.println("Student Data Loaded");

		};
	}

}
