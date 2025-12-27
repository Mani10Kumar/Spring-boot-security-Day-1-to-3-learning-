package com.student.ss.service;

import java.util.List;

import com.student.ss.exception.AddressNotFoundException;
import com.student.ss.exception.StudentNotFoundException;
import com.student.ss.model.Address;
import com.student.ss.model.Teacher;

public interface AddressService {
	public Address addAddress(int id,Address add) throws StudentNotFoundException;
	public List<Address> getAddressById(int id) throws AddressNotFoundException;
	public Teacher addTeacherDetails(Teacher tec);
}
