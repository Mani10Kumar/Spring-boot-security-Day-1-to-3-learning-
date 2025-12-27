package com.student.ss.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.ss.exception.TeachersdAlreadyExistException;
import com.student.ss.imple.TeacherImplement;
import com.student.ss.model.Teacher;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/teacher")
public class TeacherController {

	TeacherImplement ser;

	public TeacherController(TeacherImplement ser) {
		super();
		this.ser = ser;
	}
	@PostMapping("/add/teacher/details")
	public ResponseEntity<?>post(@RequestBody Teacher tech) throws TeachersdAlreadyExistException{
		ResponseEntity<?> response =null;
		response=new ResponseEntity<>(ser.addTeacherDetails(tech),HttpStatus.OK);
		return response;
	}
}
