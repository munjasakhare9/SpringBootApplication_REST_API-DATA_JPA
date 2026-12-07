package com.demo;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.demo.model.Student;
import com.demo.service.StudentService;

@SpringBootApplication
public class App {
	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(App.class, args);
		// StudentService ss = context.getBean(StudentService.class);

		// display All
		/*
		 * List<Student> list = ss.findAll(); list.forEach(System.out::println);
		 */

		/*
		 * Student s = new Student(); s.setName("Gita Sharma"); s.setCity("Kolhapur");
		 * s.setPercentage(88.60);
		 */

		// save student
		/*
		 * Student student = ss.save(s); System.out.println(student);
		 */

		// find by name
		/*
		 * Student student = ss.findByName("QJDJKMDLSX"); System.out.println(student);
		 */

	}
}
