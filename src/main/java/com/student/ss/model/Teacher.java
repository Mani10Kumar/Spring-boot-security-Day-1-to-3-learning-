package com.student.ss.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Teacher {
	
	@jakarta.persistence.Id
	private int tId;
	private String teacherName;
	@jakarta.persistence.ManyToMany(mappedBy = "teacher")
	@JsonIgnore
	private List<Student> student=new ArrayList<>();
}
