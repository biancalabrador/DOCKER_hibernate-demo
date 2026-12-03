package com.spring.hibernate_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;
import com.spring.hibernate_demo.dao.StudentDao;
import com.spring.hibernate_demo.entity.Student;
// import java.util.List;

@SpringBootApplication
public class HibernateDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(HibernateDemoApplication.class, args);
	}

  @Bean
  CommandLineRunner commandLineRunner(StudentDao studentDao) {
    return runner -> {
      createStudent(studentDao);
      // readStudent(studentDao);
      // queryStudent(studentDao);
      // querySudentByLastName(studentDao);
      // updateStudent(studentDao);
      // deleteStudent(studentDao);
      // deleteAllStudents(studentDao);
    };
  }

  public void deleteAllStudents(StudentDao studentDao) {
    System.out.println("Deleting all student informations...");
    int rowsDeleted = studentDao.deleteAll();
    System.out.println("Number of deleted row count: " + rowsDeleted);
  }

  // public void deleteStudent(StudentDao studentDao) {
  //   int id = 11;
  //   System.out.println("Deleting student id: " + id);
  //   studentDao.delete(id);
  // }

  // private void updateStudent(StudentDao studentDao) { 
  //   int id = 1;
  //   System.out.println("Student id: " + id);
  //   Student student = studentDao.findById(id);
  //   System.out.println("Updating student name...");
  //   student.setFirstName("Dark");
  //   studentDao.update(student);
  //   System.out.println("Updated student information: " + student);

  // }

  // private void queryStudent(StudentDao studentDao) {
  //   System.out.println("Retrieving all students...");
  //   List<Student> students = studentDao.findAll();
  //   for (Student s : students) {
  //     System.out.println(s);
  //   }
  // }
  // private void querySudentByLastName(StudentDao studentDao) {
  //   System.out.println("Retrieving students by last name...");
  //   List<Student> students = studentDao.findByLastName("Andal");
  //   for (Student s : students) {
  //     System.out.println(s);
  //   }
  // }

  // public void readStudent(StudentDao studentDao) {
  //   System.out.println("Retrieving student information...");
  //   Student student = studentDao.findById(10);
  //   System.out.println("Found student: " + student);
  // }

  private void createStudent(StudentDao studentDao) {
    System.out.println("Creating student information...");
    Student student = new Student("Leo", "Abasula", "leoven@example.com");
    System.out.println("Saving student information...");
    studentDao.save(student);
    System.out.println("Saved student. Generated id: " + student.getId());
  }

}