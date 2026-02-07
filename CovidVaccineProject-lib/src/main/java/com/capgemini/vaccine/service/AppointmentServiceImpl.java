package com.capgemini.vaccine.service;

import java.util.List;

import org.hibernate.validator.cfg.context.ReturnValueConstraintMappingContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.capgemini.vaccine.entity.Appointment;
import com.capgemini.vaccine.repository.AppointmentRepository;
@Service
public class AppointmentServiceImpl implements AppointmentService{
	 @Autowired
	 public AppointmentRepository appointmentRepository;


	@Override
	public Appointment getAppointment(long appointmentId) {
	    return appointmentRepository.findById(appointmentId).orElse(null);
	}
	@Override
	public Appointment addAppointment(Appointment app) {
		return appointmentRepository.save(app);	
	}
	@Override
	@Transactional
	public Appointment approveAppointment(Appointment appointment) {
		return appointmentRepository.save(appointment);
	}
	@Autowired
	public List<Appointment> findAllAppointment() {
		System.out.println(appointmentRepository.getClass().getName());
	List<Appointment> appList = appointmentRepository.findAll();
	return appList;
	}
	@Override
	public List<Appointment> findAllBookedAppointmentsService() {
		// TODO Auto-generated method stub
		return appointmentRepository.findAllBookedAppointments();
	}
	@Override
	public List<Appointment> checkForBookedAppointments(long userId) {
		// TODO Auto-generated method stub
		return appointmentRepository.checkForBookedAppointments(userId);
	}
}
