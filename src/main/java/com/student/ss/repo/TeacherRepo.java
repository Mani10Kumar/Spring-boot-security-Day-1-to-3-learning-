package com.student.ss.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.student.ss.model.Teacher;
@Repository
public interface TeacherRepo extends JpaRepository<Teacher, Integer>{

}
