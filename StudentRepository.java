package com.Studentapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Studentapp.entity.StudentEntity;

public interface StudentRepository  extends JpaRepository<StudentEntity,Long> {

}
