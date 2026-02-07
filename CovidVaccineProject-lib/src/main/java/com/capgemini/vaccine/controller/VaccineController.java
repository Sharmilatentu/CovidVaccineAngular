package com.capgemini.vaccine.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.capgemini.vaccine.entity.Dose;
import com.capgemini.vaccine.entity.Vaccine;
import com.capgemini.vaccine.service.VaccineService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/vaccine")
public class VaccineController {
	@Autowired
	private VaccineService vaccineService;
	@PostMapping
public Vaccine addVaccine(@RequestBody Vaccine vaccine) {
	return vaccineService.addVaccine(vaccine);
	
}
	
/*
 * @GetMapping public Vaccine getVaccineDetails(@PathVariable int vaccineId) {
 * return VaccineService.getVaccine(vaccineId()); }
 */
}
