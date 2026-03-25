package com.qwert;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.xml.bind.annotation.XmlRootElement;
import java.util.*;

@XmlRootElement(name = "student")
public class Student {
    @JsonProperty("id")
    private int studentId;
    @JsonProperty("name")
    private String  studentName;
    @JsonProperty("result")
    private String studentResult;

    public Student() {
    }

    public Student(int studentId, String studentName, String studentResult) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentResult = studentResult;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentResult() {
        return studentResult;
    }

    public void setStudentResult(String studentResult) {
        this.studentResult = studentResult;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", studentName=" + studentName +
                ", studentResult=" + studentResult +
                '}';
    }
}