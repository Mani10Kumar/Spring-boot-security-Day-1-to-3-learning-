package com.student.ss.controller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.ss.exception.AddressNotFoundException;
import com.student.ss.exception.StudentNotFoundException;
import com.student.ss.imple.AddressImplement;
import com.student.ss.model.Address;

@RestController
@RequestMapping("/address")
public class AddressController {

	private static Logger log=LogManager.getLogger(AddressController.class);
	
	AddressImplement ser;

	public AddressController(AddressImplement ser) {
		super();
		this.ser = ser;
	}
	
	@PostMapping("/add/address/details/{id}")
	public ResponseEntity<?> post(@PathVariable int id,@RequestBody Address add)throws   
	StudentNotFoundException{
		ResponseEntity<?> response=null;
		response=new ResponseEntity<>(ser.addAddress(id, add),HttpStatus.OK);
		log.info("hello mani you added the addres of student succesfully");
		return response;
	}
	
	@GetMapping("/get/listAddress/details/{id}")
	public ResponseEntity<?> post(@PathVariable int  id) throws  AddressNotFoundException{
		ResponseEntity<?> response=null;
		response=new ResponseEntity<>(ser.getAddressById(id),HttpStatus.OK);
		return response;
		
	}
}
