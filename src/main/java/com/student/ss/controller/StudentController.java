package com.student.ss.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.student.ss.exception.StudentAlreadyExistException;
import com.student.ss.exception.StudentAlreadyExistExeption;
import com.student.ss.exception.StudentNotFoundException;
import com.student.ss.imple.StudentImplement;
import com.student.ss.model.Student;

@RestController
@RequestMapping("/student")
public class StudentController {

	StudentImplement serimpl;

	public StudentController(StudentImplement serimpl) {
		super();
		this.serimpl = serimpl;
	}

	@PostMapping("/add/student/details")
	public ResponseEntity<?> post(@RequestBody Student std) throws StudentAlreadyExistExeption, StudentAlreadyExistException{
		ResponseEntity<?> response=null;
		response=new ResponseEntity<>(serimpl.addDetails(std),HttpStatus.OK);
		return response;
		
	}
//@CrossOrigin(origins="http://localhost:4200/")
	@GetMapping("/getall/student/details")
	public ResponseEntity<?> get() throws StudentNotFoundException{
		ResponseEntity<?> response=null;
		response=new ResponseEntity<>(serimpl.getALLDetails(),HttpStatus.OK);
		return response;
	}
	@GetMapping("/get/student/details/{id}")
	public ResponseEntity<?> get(@PathVariable int id) throws StudentAlreadyExistExeption, StudentNotFoundException{
		ResponseEntity<?> response=null;
		response=new ResponseEntity<>(serimpl.getStudentDetailsByID(id),HttpStatus.OK);
		return response;
		
	}
	@PutMapping("/get/student/details")
	public ResponseEntity<?> put(@RequestBody Student std) throws StudentAlreadyExistExeption, StudentNotFoundException{
		ResponseEntity<?> response=null;
		response=new ResponseEntity<>(serimpl.editStudentDetails(std),HttpStatus.OK);
		return response;
		
	}
	@DeleteMapping("/get/student/details/{id}")
	public ResponseEntity<?> delete(@PathVariable int id) throws StudentAlreadyExistExeption, StudentNotFoundException{
		ResponseEntity<?> response=null;
		response=new ResponseEntity<>(serimpl.deleteStudent(id),HttpStatus.OK);
		return response;
		
	}
	
	@GetMapping("/get/dto/student/details")
	public ResponseEntity<?> getAllDto() throws StudentAlreadyExistExeption, StudentNotFoundException{
		ResponseEntity<?> response=null;
		response=new ResponseEntity<>(serimpl.getAllDetailsUsingDto(),HttpStatus.OK);
		return response;
		
	}
	@GetMapping("/get/dto/studentdto/details/{id}")
	public ResponseEntity<?> getdto(@PathVariable int id) throws StudentNotFoundException{
		ResponseEntity<?> response=null;
		response=new ResponseEntity<>(serimpl.getStudentDtoByUsingId(id),HttpStatus.OK);
		return response;
		
	}
	@GetMapping("/get/studentdto/grade/details/{grad}")
	public ResponseEntity<?> get(@PathVariable String grad) throws StudentAlreadyExistExeption, StudentNotFoundException{
		ResponseEntity<?> response=null;
		response=new ResponseEntity<>(serimpl.getStudentDToByGrade(grad),HttpStatus.OK);
		return response;
		
	}
	
	@PutMapping("/add/mapping/details/{sid}/{tid}")
	public ResponseEntity<?> put(@PathVariable int sid,@PathVariable int tid) throws StudentAlreadyExistExeption{
		ResponseEntity<?> response=null;
		response=new ResponseEntity<>(serimpl.assignTeacherToStudent(sid, tid),HttpStatus.OK);
		return response;
		
	}
    @GetMapping("/profile")
    @ResponseBody
    public String profile(Authentication auth){
        return "Welcome " + auth.getName();
    }


    @GetMapping("/public")
    @ResponseBody
    public String pub() {
        return "public";
    }

    @GetMapping("/user")
    @ResponseBody
    public String user() {
        return "user";
    }

    @GetMapping("/admin")
    @ResponseBody
    public String admin() {
        return "ADMIN";
    }
}
