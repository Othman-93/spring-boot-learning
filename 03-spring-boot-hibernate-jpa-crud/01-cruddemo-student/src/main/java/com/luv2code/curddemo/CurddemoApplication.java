package com.luv2code.curddemo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

import com.luv2code.curddemo.DAO.StudentDAO;
import com.luv2code.curddemo.entity.Student;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CurddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CurddemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(StudentDAO studentDAO) {
		return runner -> {
			// ctreateStudent(studentDAO);
			readStudent(studentDAO);
	};

	}

	private void readStudent(StudentDAO studentDAO) {
		//create a student object
		System.out.println("Creating a new student object . . .");
		Student temStudent = new Student("Aya", "Alousi", "Aya.alousi@gmail.com");			
		//save the student 
		studentDAO.save(temStudent);
		//display id of the saved student
		 int theId = temStudent.getId();
		 System.out.println("Saved student. Generated id: " + theId);
		//retrive student based on the id: primeray key
		System.out.println("retriving student from database . . .");
		 Student myStudent = studentDAO.findById(theId);

		//display student 
		System.out.println("Found the student: " + myStudent);
	}

	private void ctreateStudent(StudentDAO studentDAO) {
		//create the student object 
		System.out.println("Creating a new student object . . . ");
		Student tempStudent = new Student("Othman", "Alousi", "othman.alousi@gmail.cim");
		//save the student object
		System.out.println("Saving the student . . . ");
		studentDAO.save(tempStudent);
		//display id of the saved object
		System.out.println("Saved student. Generated id: " + tempStudent.getId());
		
	}
}
