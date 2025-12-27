//package com.student.ss.gexception;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.ControllerAdvice;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//
//import com.student.ss.exception.StudentNotFoundException;
//
//
//@ControllerAdvice
//public class GlobalException {
//	
//	@ExceptionHandler(StudentNotFoundException.class)
//	public ResponseEntity<String>handleStudentNotFoundException(StudentNotFoundException studentNotFoundException){
//		return new ResponseEntity<>("Student not found",HttpStatus.BAD_REQUEST);
//	}
//	
//	
//	
//}
