package com.anilit.repository;

import com.anilit.entity.StudentEntity;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
class StudentRepositoryTest {

    @Inject
    StudentRepository studentRepository;

    @Test
    void listAll(){
        List<StudentEntity> studentList = studentRepository.listAll();
        assertFalse(studentList.isEmpty());
        assertEquals(studentList.size(), 10);
        assertEquals(studentList.get(0).getName(), "Anil");
    }

    @Test
    void findById(){
        StudentEntity student = studentRepository.findById(1L);
        assertNotNull(student);
        assertEquals(student.getStudentId(), 1L);
        assertEquals(student.getBranch(), "ECE");
        assertEquals(student.getName(), "Anil");

    }

    @Test
    void getStudentListByBranch(){
        List<StudentEntity> studentList = studentRepository.getStudentListByBranch("CS");

        assertFalse(studentList.isEmpty());
        assertEquals(studentList.size(), 4);

    }

}