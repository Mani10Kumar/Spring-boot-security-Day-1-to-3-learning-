package com.student.ss;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.student.ss.dto.StudentDto;
import com.student.ss.mapper.StudentMapper;
import com.student.ss.model.Student;

@SpringBootApplication
public class StudentSpringSecurityApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentSpringSecurityApplication.class, args);
	}
    @Bean
	public StudentMapper getMapper() {
		return new StudentMapper() {
			
			@Override
			public Student convertToEntity(StudentDto stddto) {
				// TODO Auto-generated method stub
				return null;
			}
			
			@Override
			public StudentDto convertToDto(Student std) {
				// TODO Auto-generated method stub
				return null;
			}
		};
	}
}
