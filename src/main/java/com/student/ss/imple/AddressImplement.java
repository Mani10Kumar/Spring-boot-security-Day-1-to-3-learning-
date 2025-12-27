package com.student.ss.imple;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.ss.exception.AddressNotFoundException;
import com.student.ss.exception.StudentNotFoundException;
import com.student.ss.model.Address;
import com.student.ss.model.Student;
import com.student.ss.model.Teacher;
import com.student.ss.repo.AdressRepo;
import com.student.ss.repo.StudentRepo;
import com.student.ss.service.AddressService;

@Service
public class AddressImplement implements AddressService{
	//here we implement the logger class 
		private static Logger log=LogManager.getLogger(AddressImplement.class); 
		
    @Autowired
	StudentRepo srepo;
	@Autowired
	AdressRepo arepo;
	
	@Override
	public Address addAddress(int id, Address add) throws StudentNotFoundException {
		Student std=srepo.getDetailsById(id);
		if(std!=null) {
			add.setStudent(std);
			log.info("hello mani good job");//logger 
			return arepo.save(add);
		}else {
			log.error("student not exist ");
			throw new StudentNotFoundException();
		}
	}

	@Override
	public List<Address> getAddressById(int id) throws AddressNotFoundException {
		List<Address> add=null;
		if(arepo.existsById(id)) {
			add=arepo.getAddressListById(id);
			return add;
		}else {
			throw new AddressNotFoundException();
		}
	}

	@Override
	public Teacher addTeacherDetails(Teacher tec) {
		// TODO Auto-generated method stub
		return null;
	}

}
