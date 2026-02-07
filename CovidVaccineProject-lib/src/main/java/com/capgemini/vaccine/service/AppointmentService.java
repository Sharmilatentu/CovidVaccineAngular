package com.capgemini.vaccine.service;

import java.util.List;

import org.springframework.data.repository.query.Param;

import com.capgemini.vaccine.entity.Appointment;

public interface AppointmentService {
	public Appointment getAppointment(long appointmentId );
    public Appointment addAppointment(Appointment app);
	public Appointment approveAppointment(Appointment appointment );
	public List<Appointment> findAllAppointment() ;
	 List<Appointment> findAllBookedAppointmentsService();
	 List<Appointment> checkForBookedAppointments(long userId);

}
