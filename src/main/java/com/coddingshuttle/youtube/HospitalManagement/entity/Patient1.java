package com.coddingshuttle.youtube.HospitalManagement.entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
//import sun.jvm.hotspot.gc.shared.Generation;
@Entity
public class Patient1 {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long Id;
	
	@Column(nullable=false,length=40)
	private String Name;
	
//	@Column(nullable=false,)
	private LocalDate Birthdate;
	
	@Column(nullable=false,unique=true)
	private String email;
	
	private String Gender;
	
	@CreationTimestamp
	@Column(updatable=false)
	private LocalDateTime createdAt;
	
	
	@OneToOne
	@JoinColumn(name="Patient_id")// connected to patient1
	private Insurance insurance;
	
	
	
    	

}
