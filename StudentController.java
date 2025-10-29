package com.Studentapp.controller;

import java.util.Collection;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Studentapp.service.StudentServive;
import com.Studentapp.studentdto.StudentCreateDTO;
import com.Studentapp.studentdto.StudentResponseDTO;
import com.Studentapp.studentdto.StudentUpdateDTO;

@RestController

@RequestMapping("/api/students")

public class StudentController {
	




    private final StudentServive service;

    public StudentController(StudentServive service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<StudentResponseDTO> create(@RequestBody StudentCreateDTO dto) {
        return new ResponseEntity<>(service.createStudent(dto), HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<StudentResponseDTO> update(@PathVariable Long id, @RequestBody StudentUpdateDTO dto) {
        return ResponseEntity.ok(service.updateStudent(id, dto));
    }

    @GetMapping("/surya/{id}")
    public ResponseEntity<StudentResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getStudentbyid(id));
    }

    @GetMapping("/getall")
    public ResponseEntity<Collection<StudentResponseDTO>> getAll() {
        return ResponseEntity.ok(service.getAllStudents());
    }

    @DeleteMapping("/suryad/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}
	
	


