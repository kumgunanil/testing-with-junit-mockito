package com.anilit.resource;

import com.anilit.entity.StudentEntity;
import com.anilit.repository.StudentRepository;
import io.quarkus.test.InjectMock;
import io.quarkus.test.Mock;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
class StudentResourceTest {

    @Inject
    StudentResource studentResource;

    @InjectMock
    StudentRepository studentRepository;

    StudentEntity studentEntity;

    @BeforeEach
    void setUp() {
        studentEntity = new StudentEntity();
        studentEntity.setName("Anil");
        studentEntity.setBranch("ECE");
    }

    @Test
    void createStudent() {

        StudentEntity s = new StudentEntity(1L, "CS", "Rahul");

        Mockito.doNothing().when(studentRepository).persist(s);
        Mockito.when(studentRepository.isPersistent(s)).thenReturn(true);

        Response response = studentResource.createStudent(s);

        assertNotNull(response);
        assertNull(response.getEntity());
        assertEquals(response.getStatus(), Response.Status.CREATED.getStatusCode());
        assertNotNull(response.getLocation());

    }

    @Test
    void getAllStudent() {
        List<StudentEntity> studentEntityList = new ArrayList<>();
        studentEntityList.add(new StudentEntity(1L, "ECE", "Anil"));
        studentEntityList.add(new StudentEntity(2L, "ECE", "Rahul"));
        studentEntityList.add(new StudentEntity(3L, "CS", "Neeraj"));

        Mockito.when(studentRepository.listAll()).thenReturn(studentEntityList);

        Response response = studentResource.getAllStudent();
        assertNotNull(response);
        assertNotNull(response.getEntity());
        assertEquals(response.getStatus(), Response.Status.OK.getStatusCode());

        List<StudentEntity> studentEntityList1 = (List<StudentEntity>) response.getEntity();
        assertEquals(studentEntityList1.size(), 3);

    }

    @Test
    void getCSSStudentList() {
    }

    @Test
    void getStudentId() {
        StudentEntity studentEntity1 = new StudentEntity(4L, "ME", "Anil");

        //Mockito.when(studentRepository.findById(4L)).thenReturn(studentEntity1);
        Mockito.when(studentRepository.findById(ArgumentMatchers.any(Long.class))).thenReturn(studentEntity1);

        Response response = studentResource.getStudentId(4L);

        assertNotNull(response);
        assertNotNull(response.getEntity());
        assertEquals(response.getStatus(), Response.Status.OK.getStatusCode());

        StudentEntity sr = (StudentEntity) response.getEntity();

        assertEquals(sr.getName(), "Anil");
        assertEquals(sr.getBranch(), "ME");

    }

    @Test
    void getStudentIdKO() {

        Mockito.when(studentRepository.findById(ArgumentMatchers.any(Long.class))).thenReturn(null);

        Response response = studentResource.getStudentId(5L);

        assertNotNull(response);
        assertEquals(response.getStatus(), Response.Status.NO_CONTENT.getStatusCode());

    }

    @Test
    void updateStudent() {
        StudentEntity studentEntity1 = new StudentEntity(4L, "ME", "Anil");
        Mockito.when(studentRepository.findById(ArgumentMatchers.any(Long.class))).thenReturn(studentEntity1);

        StudentEntity newUpdateStudent = new StudentEntity();
        newUpdateStudent.setName("Mahesh");
        Response response = studentResource.updateStudent(newUpdateStudent, 4L);

        assertNotNull(response);
        assertNotNull(response.getEntity());
        assertEquals(response.getStatus(), Response.Status.OK.getStatusCode());

        StudentEntity sr = (StudentEntity) response.getEntity();

        assertEquals(sr.getName(), "Mahesh");
        assertEquals(sr.getBranch(), "ME");


    }

    @Test
    void deleteStudentById() {
    }
}