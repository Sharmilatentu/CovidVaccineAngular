package com.capgemini.vaccine.service;

import java.time.LocalDate;

import org.hibernate.validator.cfg.context.ReturnValueConstraintMappingContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.vaccine.entity.Appointment;
import com.capgemini.vaccine.entity.Dose;
import com.capgemini.vaccine.entity.Vaccine;
import com.capgemini.vaccine.repository.AppointmentRepository;
import com.capgemini.vaccine.repository.VaccineRepository;
@Service
public class VaccineServiceImpl implements VaccineService{
	@Autowired
	private VaccineRepository vaccineRepo;
	@Override
	public Vaccine addVaccine(Vaccine vaccine) {
	return vaccineRepo.save(vaccine);
}

}

	
