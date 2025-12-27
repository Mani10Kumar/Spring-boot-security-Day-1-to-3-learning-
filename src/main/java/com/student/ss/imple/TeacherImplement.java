package com.student.ss.imple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.ss.exception.TeachersdAlreadyExistException;
import com.student.ss.model.Teacher;
import com.student.ss.repo.TeacherRepo;
import com.student.ss.service.TeacherService;
@Service
public class TeacherImplement implements TeacherService{

	@Autowired
	TeacherRepo repo;
	
	@Override
	public Teacher addTeacherDetails(Teacher tec) throws TeachersdAlreadyExistException {
		if(repo.existsById(tec.getTId())) {
			throw new TeachersdAlreadyExistException();
		}else {
			return repo.save(tec);
		}
	}

}
