package com.capgemini.vaccine.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.validation.constraints.NotBlank;

@Entity
public class Vaccine {
	@Id
	@GeneratedValue
	private int vaccineId;
	@NotBlank(message = "Vaccine name must enter")
	private String vaccineName;
	private String description;
	
	
	public Vaccine() {
		super();
	}
	
	public int getVaccineId() {
		return vaccineId;
	}
	
	public void setVaccineId(int vaccineId) {
		this.vaccineId = vaccineId;
	}
	public String getVaccineName() {
		return vaccineName;
	}
	public void setVaccineName(String vaccineName) {
		this.vaccineName = vaccineName;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
	
	
}
