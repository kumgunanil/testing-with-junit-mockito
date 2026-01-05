package com.anilit.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Student")
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentId;

    private String branch;
    private String name;

    public StudentEntity() {
    }

    public StudentEntity(Long studentId, String branch, String name) {
        this.studentId = studentId;
        this.branch = branch;
        this.name = name;
    }

    // getters & setters
    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
