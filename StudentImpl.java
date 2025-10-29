package com.Studentapp.service;

import java.util.Collection;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.Studentapp.entity.StudentEntity;
import com.Studentapp.exception.ResourceNotFoundException;
import com.Studentapp.repository.StudentRepository;
import com.Studentapp.studentdto.StudentCreateDTO;
import com.Studentapp.studentdto.StudentResponseDTO;
import com.Studentapp.studentdto.StudentUpdateDTO;

@Service

public class StudentImpl   implements StudentServive{
	
	
	private final StudentRepository repo ;
	private final   ModelMapper mapper ;
	
	public StudentImpl(StudentRepository repo, ModelMapper mapper){

	this.repo=repo;
    this.mapper=mapper;
}

	@Override
	public StudentResponseDTO createStudent(StudentCreateDTO createDTO) {
		StudentEntity student =  mapper.map(createDTO ,StudentEntity.class);
		 StudentEntity saved = repo.save(student);
		return  mapper.map(saved, StudentResponseDTO.class);
	}

	@Override
	public StudentResponseDTO updateStudent(Long id, StudentUpdateDTO updateDTO) {
		 StudentEntity student = repo.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Student", "id", id));

	        mapper.map(updateDTO, student); //updates only fields present in DTO
	        StudentEntity updated = repo.save(student);
		
		return mapper.map(updated, StudentResponseDTO.class);
	}

	@Override
	public StudentResponseDTO getStudentbyid(Long id) {
		 StudentEntity student = repo.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Student", "id", id));
	        return mapper.map(student, StudentResponseDTO.class);
	    }
	

	@Override
	public Collection<StudentResponseDTO> getAllStudents() {
		return repo.findAll().stream()
                .map(s -> mapper.map(s, StudentResponseDTO.class))
                .collect(Collectors.toList());
	}

	@Override
	public void deleteStudent(Long id) {
		StudentEntity student = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", "id", id));
        repo.delete(student);
		
	}
}
