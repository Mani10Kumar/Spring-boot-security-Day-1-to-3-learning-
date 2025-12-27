package com.student.ss.imple;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.ss.dto.StudentDto;
import com.student.ss.exception.StudentAlreadyExistException;
import com.student.ss.exception.StudentNotFoundException;
import com.student.ss.mapper.StudentMapper;
import com.student.ss.model.Student;
import com.student.ss.model.Teacher;
import com.student.ss.repo.StudentRepo;
import com.student.ss.repo.TeacherRepo;
import com.student.ss.service.StudentService;
@Service
public class StudentImplement implements StudentService{

	@Autowired
	StudentRepo repo;
	@Override
	public Student addDetails(Student std) throws StudentAlreadyExistException {
		if(repo.existsById(std.getRollNo())) {
			throw new StudentAlreadyExistException("Student already exist");
		}else {
		return repo.save(std);	
		}
	}

	@Override
	public List<Student> getALLDetails() throws StudentNotFoundException {
		List<Student> stAll=repo.findAll();
		if(stAll.isEmpty()) {
			throw new StudentNotFoundException("Not Found");
		}else {
		return stAll;	
		}
	}

	@Override
	public Student getStudentDetailsByID(int id) throws StudentNotFoundException {
		Student std=null;
		if(repo.findById(id).isEmpty()) {
			throw new StudentNotFoundException("Not Found");
		}else {
			std=repo.getDetailsById(id);
		}
		return std;
	}

	@Override
	public Student editStudentDetails(Student std) throws StudentNotFoundException {
		Student stu=repo.getDetailsById(std.getRollNo());
		
		if(stu!=null) {
			stu.setStudentName(std.getStudentName());
			stu.setClas(std.getClas());
			stu.setFatherName(std.getFatherName());
			stu.setGrade(std.getGrade());
			stu.setMotherName(std.getMotherName());
	       repo.save(std);
		}else {
			throw new StudentNotFoundException("Not Found");
		}
		return stu;
	}

	@Override
	public String deleteStudent(int sid) throws StudentNotFoundException {
       Student std=repo.getDetailsById(sid);
       if(std!=null) {
          repo.deleteById(sid);
          return "Deleted";
       }else {
    	   throw new StudentNotFoundException("Not Found");
       }
	}
    @Autowired 
	StudentMapper smap;
	@Override
	public List<StudentDto> getAllDetailsUsingDto() throws StudentNotFoundException {
		List<Student> std=repo.findAll();
		StudentDto stddto=new StudentDto();
		
		List<StudentDto> stdlist=new ArrayList<>();
		
		for(Student s:std) {
			stddto=smap.convertToDto(s);
			stdlist.add(stddto);
		}
		if(stdlist.isEmpty()) {
			throw new StudentNotFoundException();
		}else {
			return stdlist;
		}
	}

	@Override
	public StudentDto getStudentDtoByUsingId(int id) throws StudentNotFoundException {
		Student std=repo.getDetailsById(id);
		StudentDto stddto=new  StudentDto();
		stddto=smap.convertToDto(std);
	if(stddto==null) {
		throw new StudentNotFoundException();
	}else {
		return stddto;
	}
	}

	@Override
	public List<StudentDto> getStudentDToByGrade(String grad) throws StudentNotFoundException {
		List<Student> std=repo.getStudentByGrade(grad);
		
		StudentDto stddto=new StudentDto();
		
		List<StudentDto> stdlist=new ArrayList<>();
		for(Student s:std) {
			stddto=smap.convertToDto(s);
			stdlist.add(stddto);
		}
if(stdlist.isEmpty()) {
	throw new StudentNotFoundException();
}else {
	return stdlist;
}
	}
	@Autowired
	TeacherRepo trepo;
	@Override
	public Student assignTeacherToStudent(int sid, int tid) {
		List<Teacher> teacher=null;
		Student std=repo.findById(sid).get();
		Teacher tec=trepo.findById(tid).get();
		teacher=std.getTeacher();
		teacher.add(tec);
		std.setTeacher(teacher);
		return repo.save(std);
	}

}
