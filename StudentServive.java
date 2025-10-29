package com.Studentapp.service;

import java.util.Collection;

import com.Studentapp.studentdto.StudentCreateDTO;
import com.Studentapp.studentdto.StudentResponseDTO;
import com.Studentapp.studentdto.StudentUpdateDTO;

public interface StudentServive {
	
	
	
	StudentResponseDTO createStudent(StudentCreateDTO  createDTO);
	StudentResponseDTO updateStudent(Long id,StudentUpdateDTO  updateDTO);
	StudentResponseDTO getStudentbyid(Long id);
	Collection<StudentResponseDTO> getAllStudents();
	void deleteStudent(Long id);
}
