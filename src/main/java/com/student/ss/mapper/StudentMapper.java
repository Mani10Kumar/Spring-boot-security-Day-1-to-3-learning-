package com.student.ss.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.student.ss.dto.StudentDto;
import com.student.ss.model.Student;

@Mapper
public interface StudentMapper {


	@Mapping(source="stddto.roll",target="rollNo")
	@Mapping(source="stddto.name",target="studentName")
	@Mapping(source="stddto.grade",target="grade")
	public Student convertToEntity(StudentDto stddto);
	
	@Mapping(source="std.rollNo",target="roll")
	@Mapping(source="std.studentName",target="name")
	@Mapping(source="std.grade",target="grade")
	public StudentDto convertToDto(Student std);
}
