package com.capgemini.vaccine.service;

import org.springframework.web.bind.annotation.PathVariable;

import com.capgemini.vaccine.entity.Dose;
import com.capgemini.vaccine.entity.Vaccine;

public interface VaccineService {
	public Vaccine addVaccine( Vaccine vaccine); 
}
