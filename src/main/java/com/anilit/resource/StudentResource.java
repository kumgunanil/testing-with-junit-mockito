package com.anilit.resource;

import com.anilit.entity.StudentEntity;
import com.anilit.repository.StudentRepository;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;

import java.net.URI;
import java.util.List;


@Path("/students")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class StudentResource {

    @Inject
    StudentRepository studentRepository;

    @POST
    @Path("/addStudent")
    @Transactional
    public Response addStudent(StudentEntity studentEntity) {

        // IMPORTANT: do NOT accept ID from client
        studentEntity.setStudentId(null);

        studentRepository.persist(studentEntity);

        return Response
                .created(URI.create("/student/" + studentEntity.getStudentId()))
                .entity(studentEntity)
                .build();
    }

    @GET
    @Path("/student/{id}")
    public Response getStudentById(@PathParam("id") Long id) {

        StudentEntity student = studentRepository.findById(id);

        if (student == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.ok(student).build();
    }

    @GET
    @Path("/getAllStudent")
    public Response getStudentList() {
        return Response.ok(studentRepository.listAll()).build();
    }

    //create (Add a new student)

    @POST
    @Transactional
    public Response createStudent(@RequestBody StudentEntity studentEntity) {
        studentRepository.persist(studentEntity);
        if (studentRepository.isPersistent(studentEntity)) {
            // localhost:8088/student/id
            return Response.created(URI.create("/student/" + studentEntity.getStudentId())).build();
        }
        return Response.ok(Response.status(Response.Status.BAD_REQUEST)).build();
    }

    @GET
    public Response getAllStudent() {
        //Response studentList = Response.ok(studentRepository.listAll()).build();
        //return Response.ok(studentList).build();

        return Response.ok(studentRepository.listAll()).build();
    }

    @GET
    @Path("branch/{branch}")
    public Response getCSSStudentList(@PathParam("branch") String branch) {
        List<StudentEntity> studentList = studentRepository.list("branch", branch);
        return Response.ok(studentList).build();
    }

    @GET
    @Path("/{id}")
    public Response getStudentId(@PathParam("id") Long id) {
        StudentEntity student = studentRepository.findById(id);
        if (student != null)
            return Response.ok(student).build();
        else
        return Response.status(Response.Status.NO_CONTENT).build();
    }

    @POST
    @Path("/update/{id}")
    public Response updateStudent(@RequestBody StudentEntity studentUpdate, @PathParam("id") Long id) {
        StudentEntity student = studentRepository.findById(id);
        if (student != null) {
            student.setName(studentUpdate.getName());
            return Response.ok(student).build();
        }else
            return Response.status(Response.Status.BAD_REQUEST).build();
    }

    @POST
    @Path("/delete/{id}")
    public Response deleteStudentById(@PathParam("id") Long id) {
        boolean isDeleted = studentRepository.deleteById(id);
        if (isDeleted) {
            return Response.status(Response.Status.NO_CONTENT).build();
        }else
            return Response.status(Response.Status.NOT_FOUND).build();
    }



}
