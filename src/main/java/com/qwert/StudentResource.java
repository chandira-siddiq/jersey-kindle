package com.qwert;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Path("/students")
public class StudentResource {
    StudentDAO studentDAO = new StudentDAO();

    @GET
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public List<Student> getStudent() {
        return studentDAO.getAllStudent();
    }

    //GET By Student id
    @GET
    @Path("/getstudent/{id}")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Student getSaidStudent(@PathParam("id") int id) {

        List<Student> dataSheet = studentDAO.getAllStudent();

        for (Student std : dataSheet) {
            if (std.getStudentId() == id) {
                System.out.println("Said " + std + " Retrieved");
                return std;
            }
        }
        return null;
    }

    //GET By Student name
    @GET
    @Path("/getstudentname/{name}")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Student getSaidStudentName(@PathParam("name") String name) {
        List<Student> dataSheet = studentDAO.getAllStudent();
        for (Student std : dataSheet) {
            if (std.getStudentName().equals(name)) {
                System.out.println("Said " + name + " Retrieved");
                return std;
            }
        }
        System.out.println("Said Retrieval Failed");
        return null;
    }

    @POST
    @Path("/addstudent")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Student addStudent(Student s) {
        studentDAO.addStudent(s);
        return s;
    }

   // @PUT By id
    @PUT
    @Path("/updatestudent/{id}")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Student updateStudent(Student s, @PathParam("id") int id) {
        studentDAO.updateStudent(s, id);
        return s;
    }



   // @DELETE By id
    @Path("/deletestudent/{id}")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response deleteStudent(@PathParam("id") int id) {
        boolean deleted = studentDAO.deleteStudent(id);
        if (deleted) {
            return Response.ok().build();
        } else {
            return null;
        }
    }
}