package com.student.ss.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name="student")
public class Student {

	@Id
	private int rollNo;
	private String studentName;
	private String clas;
	private String fatherName;
	private String motherName;
	private String grade;
	
	@OneToMany(mappedBy = "student",cascade = CascadeType.ALL)
	@JsonIgnore
    private List<Address> addList=new ArrayList<>();
	
	@ManyToMany(cascade = CascadeType.ALL)
	@JsonIgnore
	@JoinTable(name="student_Teacher_mapping",
	joinColumns =@JoinColumn(name="rollNo"),
    inverseJoinColumns= @JoinColumn(name="teacherID")) 
	private List<Teacher> teacher=new ArrayList<>();
}
