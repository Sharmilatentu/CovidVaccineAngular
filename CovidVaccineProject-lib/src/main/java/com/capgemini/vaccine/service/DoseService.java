package com.capgemini.vaccine.service;

import java.util.List;

import org.springframework.data.repository.query.Param;

import com.capgemini.vaccine.entity.Appointment;
import com.capgemini.vaccine.entity.Dose;

public interface DoseService {
	public Dose getDose(String userName);
	//public Dose adddose(Dose dose);
	List<Dose> searchingDoseByUserId( long userId);

}
