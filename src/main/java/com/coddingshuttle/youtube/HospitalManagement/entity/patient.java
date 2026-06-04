package com.coddingshuttle.youtube.HospitalManagement.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@ToString
@Setter
@Getter
//@Table(
//        name = "patient_tbl",
//        uniqueConstraints = {
//                @UniqueConstraint(name = "Unique_name", columnNames = {"email"}),
////                @UniqueConstraint(name = "unique_patient_name_birthdate", columnNames = {"name", "birthDate"})
//        })
public class patient {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)// agar chahate ho ki spring id generate krre
	private Long id; 
	private String name;
	@Override
	public String toString() {
		return "patient [id=" + id + ", name=" + name + "]";
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	

}
