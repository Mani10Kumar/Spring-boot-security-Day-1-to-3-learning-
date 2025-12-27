package com.student.ss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.student.ss.model.Student;
@Repository
public interface StudentRepo extends JpaRepository<Student, Integer>{

	@Query("select s from Student s where s.rollNo = :id")
	public Student getDetailsById(@Param(value="id")int id);
	
	@Query("select g from Student g where g.grade = :grade")
	public List<Student> getStudentByGrade(@Param (value="grad")String grad);
}
