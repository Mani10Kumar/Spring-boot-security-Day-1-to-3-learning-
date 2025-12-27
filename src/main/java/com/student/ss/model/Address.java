package com.student.ss.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data  
@Entity
public class Address {
    @Id
	private int addressId;
	private String city;
	private String state;
	@ManyToOne
	@JoinColumn(name ="Student_Id")
	@JsonIgnore
	private Student student;
}
