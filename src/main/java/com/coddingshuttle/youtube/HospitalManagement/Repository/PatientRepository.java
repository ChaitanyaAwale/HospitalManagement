package com.coddingshuttle.youtube.HospitalManagement.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.coddingshuttle.youtube.HospitalManagement.entity.patient;

import jakarta.transaction.Transactional;

@Repository
public interface PatientRepository extends JpaRepository<patient, Long> {

	List<patient> findAll();

	patient getPatientyByName(String name);

	patient findByName(String string);
	
	// user defined query jpql
//	
//	@Query("select p from patient p where p.email=:email") // in jpql there is no*  and the table name is that of entity name as we still in jpa not database/hibernate
//	patient findByEmail(@Param("email") String email);
//we can use normal sql language aswell but remember fir enviornment mysql consider krna as in select* from table NAME
//@Query(sqlquery,nativeQuery=true)

	
	@Transactional
	@Modifying //we have to use this when we use query specificallly for modification queries
	@Query("UPDATE patient p Set p.name=:name where p.id=:id")
	int updateNameWithId(@Param("name")String name,@Param("id")Long id);

}
