package com.coddingshuttle.youtube.HospitalManagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coddingshuttle.youtube.HospitalManagement.Repository.PatientRepository;
import com.coddingshuttle.youtube.HospitalManagement.entity.patient;

import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.transaction.Transactional;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Service
//@RequiredArgsConstructor
public class PatientService {
	@Autowired
	private  PatientRepository patientRepository ;
	@Transactional
	public patient getPatientById(Long id) {

	    System.out.println("INSIDE SERVICE");

	    patient p1 = patientRepository.findById(id).orElseThrow();

	    System.out.println("Before = " + p1.getName());

	    p1.setName("yoyo");

	    System.out.println("INSIDE SERVICE2");
	    patientRepository.save(p1);

	    System.out.println("After = " + p1.getName());

	    return p1;
	}
	
	
	
	
	

}
