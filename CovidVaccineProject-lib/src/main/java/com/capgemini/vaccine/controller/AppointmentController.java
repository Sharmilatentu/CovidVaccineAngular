package com.capgemini.vaccine.controller;

import java.awt.print.Printable;

import java.security.Principal;
import java.time.LocalDate;
import java.util.List;

import javax.servlet.http.HttpSession;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.capgemini.secure.model.User;
import com.capgemini.secure.repository.UserRepository;
import com.capgemini.vaccine.dto.AppointmentDto;
import com.capgemini.vaccine.entity.Appointment;
import com.capgemini.vaccine.entity.Dose;
import com.capgemini.vaccine.entity.Vaccine;
import com.capgemini.vaccine.exception.DoseNotfoundException;
import com.capgemini.vaccine.repository.VaccineRepository;
import com.capgemini.vaccine.service.AppointmentService;
import com.capgemini.vaccine.service.DoseService;
//import com.capgemini.vaccine.util.AppointmentUtil;
//import com.capgemini.vaccine.util.AppointmentDto;
@RestController
@CrossOrigin
@RequestMapping("appointment")
public class AppointmentController {
@Autowired
private  AppointmentService appointmentService;
//private AppointmentUtil apputil;
@Autowired
private DoseService doseService;
@Autowired
UserRepository userRepository;
@Autowired
private VaccineRepository vaccineRepo;

@GetMapping("/{appointmentId}")
public Appointment getappointment( @PathVariable  long  appointmentId) {
	System.out.println(appointmentId);
	return appointmentService.getAppointment(appointmentId);
}
//@GetMapping("Offer/findAllAppointment")
//public List<Appointment> fetchAllAppointmentDetails(HttpServletRequest request)
//{HttpSession session = request.getSession();
//  String username=(String) session.getAttribute("user");
//  System.out.println(username);
//    // if(username==null) 
//{// throw new NotLoggedInException("you have not logged in");
//	// }
//	List<Appointment> app = appointmentService.findAllAppointment();
//	List<Appointment> allapps = apputil.toAppDetails(app);
//	return allapps;
//	}
//}

@PostMapping
public Appointment addappointment(@RequestBody AppointmentDto appointmentDto,Principal p ) {
	System.out.println("hello");
	User user=userRepository.findByUsername(p.getName());
List<Appointment> bookedAppointments= appointmentService.checkForBookedAppointments(user.getId());
if(bookedAppointments.size()>0) {
	throw new RuntimeException("Already u have made the appointment");
}
	Dose dose=  doseService.getDose(p.getName());
	List<Vaccine> vaccines=vaccineRepo.findByVaccineName(appointmentDto.getVaccineName());
	if(vaccines.size()==0) {
		throw new DoseNotfoundException("Incorrect vaccine ....");
	}
	System.out.println(dose);
	//System.out.println("dose 1 : "+dose.isDose1status());
	//System.out.println("dose 2 : "+dose.isDose2status());

	if(dose==null || dose.isDose1status()==false) {
		//Dose firstDose = new Dose();
		//firstDose.setDose1date(LocalDate.now());
		//firstDose.setDose1status(true);
		
		
		System.out.println("user : "+user);
		//firstDose.setUser(user);
		System.out.println( "gender:"+ user.getGender());
		Appointment appointment=new Appointment();
		//appointment.setDose(firstDose);
		appointment.setAppointmentDate(appointmentDto.getAppointmentDate());
		appointment.setDateOfBooking(LocalDate.now());
		appointment.setSlot(appointmentDto.getSlot());
		appointment.setUser(user);
		appointment.setMobileNo(appointmentDto.getMobileno());
		appointment.setBookingstatus("BOOKED");
		appointment.setDose(dose);
		System.out.println("slot ----->");
		System.out.println(appointment.getSlot());
		return appointmentService.addAppointment(appointment);
	}
	else if(dose.isDose2status()==false) {
		//dose.setDose2date(LocalDate.now());
		//dose.setDose2status(true);;
		//User user=userRepository.findByUsername(p.getName());
		dose.setUser(user);
		Appointment appointment=new Appointment();
		appointment.setDose(dose);
		System.out.println("dose :"+dose);
		appointment.setAppointmentDate(appointmentDto.getAppointmentDate());
		appointment.setDateOfBooking(LocalDate.now());
		appointment.setSlot(appointmentDto.getSlot());
		appointment.setUser(user);
		appointment.setMobileNo(appointmentDto.getMobileno());
		System.out.println("slot ----->");
		appointment.setBookingstatus("BOOKED FOR 2nd DOSE");
		System.out.println(appointment.getSlot());
		return appointmentService.addAppointment(appointment);
	}
		
	throw new DoseNotfoundException("You have done with both doses......!");
}
@PreAuthorize("hasAuthority('Admin')")
@PostMapping("approve/{appointmentId}")
public Appointment approveAppointment( @PathVariable long appointmentId, Principal p) {
	//Dose dose=  doseService.getDose(p.getName());
	
   Appointment appointment = appointmentService .getAppointment(appointmentId);
  

  // Dose dose=appointment.getDose();
   User user=appointment.getUser();
    List<Dose> doseList= doseService.searchingDoseByUserId(user.getId());
    Dose dose=null;
    System.out.println("dose size : "+doseList.size());
    if(doseList.size()>0)
    	dose=doseList.get(0);
    System.out.println("DOSE : "+dose);
   if(dose.isDose1status()==false) {
	   Dose firstDose=new Dose();
	   firstDose.setUser(user);
	   firstDose.setDose1date(LocalDate.now());
	   firstDose.setDose1status(true);
		appointment.setDose(firstDose);
	   appointment.setBookingstatus("DOSE ONE COMPLETED");
	   //call a method to send a mail ...................
   }
   else if(dose.isDose2status()==false) {
	   dose.setDose2date(LocalDate.now());
	   dose.setUser(user);
		dose.setDose2status(true);
		appointment.setDose(dose);
		   appointment.setBookingstatus("DOSE TWO COMPLETED");
   }
	return appointmentService.approveAppointment(appointment);
}
@GetMapping("/BookedAppointments")
@PreAuthorize("hasAuthority('Admin')")

public List<Appointment> findAllBookedAppointments(){
	return appointmentService.findAllBookedAppointmentsService();
}
}
