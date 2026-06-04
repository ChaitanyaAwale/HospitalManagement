package com.coddingshuttle.youtube.HospitalManagement;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.coddingshuttle.youtube.HospitalManagement.Repository.PatientRepository;
import com.coddingshuttle.youtube.HospitalManagement.entity.patient;
import com.coddingshuttle.youtube.HospitalManagement.service.PatientService;

@SpringBootTest
public class PatientTest {
	
	@Autowired
	private PatientRepository patientRepository;
	
	@Autowired
    private PatientService patientService;
	@Test
	public void testPatientRepository() {
		List<patient> patientList;
			patientList = patientRepository.findAll();
			
	
		

			
		System.out.println(patientList);
	}
	@Test
	public void testTransactionMethods() {

//	    patient patient1 = patientService.getPatientById(1L);
//
//	    System.out.println("Returned = " + patient1);
		
//		patient patient1=patientRepository.findByName("yoyo"); // ye ek single value hi return krta hai
//		List<patient> patient2=patientRepository.findByBirthDateOrEmail(birthdate,email);
//		check spring website for more methods JPA query methods
	int executed=patientRepository.updateNameWithId("chaitanya",1l);
	
		System.out.println("Information"+executed);
//	}

}
} 
 