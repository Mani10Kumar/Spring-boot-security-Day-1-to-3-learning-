package com.student.ss.service;

import java.util.List;

import com.student.ss.model.Student;
import com.student.ss.dto.StudentDto;
import com.student.ss.exception.StudentAlreadyExistException;
import com.student.ss.exception.StudentNotFoundException;

public interface StudentService {

	public Student addDetails(Student std) throws StudentAlreadyExistException;
	public List<Student> getALLDetails() throws StudentNotFoundException;
	public Student getStudentDetailsByID(int id) throws StudentNotFoundException;
	public Student editStudentDetails(Student std) throws StudentNotFoundException;
	public String deleteStudent(int sid) throws StudentNotFoundException;
	//-------------------------------
	public List<StudentDto> getAllDetailsUsingDto() throws StudentNotFoundException;
	public StudentDto getStudentDtoByUsingId(int id) throws StudentNotFoundException;
	public List<StudentDto> getStudentDToByGrade(String grad) throws StudentNotFoundException;
	//--------------------------
	Student assignTeacherToStudent(int sid,int tid); 
}
