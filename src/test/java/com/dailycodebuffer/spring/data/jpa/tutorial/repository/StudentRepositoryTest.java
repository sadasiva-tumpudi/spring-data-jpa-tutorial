package com.dailycodebuffer.spring.data.jpa.tutorial.repository;

import com.dailycodebuffer.spring.data.jpa.tutorial.entity.Guardian;
import com.dailycodebuffer.spring.data.jpa.tutorial.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest

class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @Test
    public void saveStudent(){

        Student student=Student.builder()
                .emailId("sada@gmail.com")
                .firstName("Sadasiva")
                .lastName("Tumpudi")
//                .guardianName("Radhakrishna")
//                .guardianEmail("radha@gmail.com")
//                .guardianMobile("123456789")
                .build();
        studentRepository.save(student);
    }

    @Test
    public void saveStudentWithGuardian(){

        Guardian guardian=Guardian.builder()
                .email("suhasini@gmail.com")
                .mobile("8686560901")
                .name("suhasini")
                .build();

        Student student=Student.builder()
                .emailId("siva@gmail.com")
                .firstName("Siva")
                .lastName("Tumpudi2")
                .guardian(guardian)
                .build();
        studentRepository.save(student);
    }

    @Test
    public void printAllStudent(){
        List<Student> studentList=studentRepository.findAll();
        System.out.println("studentList = " + studentList);

    }

    @Test
    public void printStudentByFirstName(){

        List<Student> students=studentRepository.findByFirstName("Sadasiva");
        System.out.println("students = " + students);
    }
    @Test
    public void printStudentByFirstNameContaining(){

        List<Student> students=studentRepository.findByFirstNameContaining("Siva");
        System.out.println("students = " + students);
    }

    @Test
    public void printStudentBasedOnGuardianName(){

        List<Student> students=studentRepository.findByGuardianName("suhasini");
        System.out.println("students = " + students);
    }

    @Test
    public void printStudentBasedOnFirstNameAndLastName(){

        List<Student> students=studentRepository.findByFirstNameAndLastName("Sadasiva","Tumpudi");
        System.out.println("students = " + students);
    }

    @Test
    public void printGetStudentByEmailAddress(){
        Student student=studentRepository.getStudentByEmailAddress("siva@gmail.com");
        System.out.println("student = " + student);
    }

    @Test
    public void printGetStudentFirstNameByEmailAddress(){
        String studentFirstName=studentRepository.getStudentFirstNameByEmailAddress("siva@gmail.com");
        System.out.println("Student FirstName = " + studentFirstName);
    }

    @Test
    public void printGetStudentByEmailAddressNative(){
        Student student=studentRepository.getStudentByEmailAddressNative("siva@gmail.com");
        System.out.println("student = " + student);
    }

    @Test
    public void printGetStudentByEmailAddressNativeNamedParam(){
        Student student=studentRepository.getStudentByEmailAddressNativeNamedParam("siva@gmail.com");
        System.out.println("student = " + student);
    }

    @Test
    public void updateStudentNameByEmailIdTest(){
      studentRepository.updateStudentNameByEmailId("Sadasiva11","sada@gmail.com");
//        System.out.println("count = " + count);
    }
}