package com.capgemini.vaccine.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.capgemini.vaccine.entity.Appointment;
import com.capgemini.vaccine.entity.Dose;
import com.capgemini.vaccine.exception.DoseNotfoundException;
import com.capgemini.vaccine.service.DoseService;

@RestController
@CrossOrigin
@RequestMapping("/dose")
public class DoseController {
	@Autowired
	private DoseService doseService;
	@PostMapping
	public Dose addDose(@RequestBody  Dose dose ) {
		System.out.println(dose);
		//return doseService.a(dose);
		throw new DoseNotfoundException("Dose not found");
	}
	@GetMapping
	public Dose getDoseDetails(Principal p) {
		System.out.println(p.getName());
		
		return doseService.getDose(p.getName());
	}
  
}
