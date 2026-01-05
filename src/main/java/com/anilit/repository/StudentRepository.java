package com.anilit.repository;

import com.anilit.entity.StudentEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class StudentRepository implements PanacheRepository<StudentEntity> {

    public List<StudentEntity> getStudentListByBranch(String branch){
        return list("Select s from StudentEntity s where s.branch=?1", branch);

    }
}
