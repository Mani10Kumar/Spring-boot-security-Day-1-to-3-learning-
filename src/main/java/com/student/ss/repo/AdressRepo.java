package com.student.ss.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.student.ss.model.Address;

@Repository
public interface AdressRepo extends JpaRepository<Address, Integer>{

	@Query(value="select s.* from address s where s.student_id=:id",nativeQuery = true)
	public List<Address> getAddressListById(@Param(value="id")int id);
	
}
