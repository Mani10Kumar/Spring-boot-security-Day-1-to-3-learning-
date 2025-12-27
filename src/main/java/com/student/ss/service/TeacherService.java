package com.student.ss.service;

import com.student.ss.exception.TeachersdAlreadyExistException;
import com.student.ss.model.Teacher;

public interface TeacherService {
	Teacher addTeacherDetails(Teacher tec) throws TeachersdAlreadyExistException;
}
