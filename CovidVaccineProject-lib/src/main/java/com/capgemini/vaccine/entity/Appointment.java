package com.capgemini.vaccine.entity;

import java.time.LocalDate;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
//import javax.persistence.EnumType;
//import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

import com.capgemini.secure.model.User;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity
public class Appointment {
	@Id
	@GeneratedValue
	@Column(name="appointment_id")
	private long appointmentId;
	private long mobileNo;
	@ManyToOne
	@JoinColumn(name="userId")
	private User user;
	@OneToOne(cascade = CascadeType.PERSIST)
	@JoinColumn(name="doseId")
	private Dose dose;
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	@JsonFormat(pattern = "dd-MM-yyyy")
	private LocalDate dateOfBooking;
	@JsonFormat(pattern = "dd-MM-yyyy")
	private LocalDate appointmentDate;
	//@Enumerated(EnumType.STRING)
	private String slot;
	private String bookingstatus;
	
	public Appointment() {
		super();
	}
	
	public long getAppointmentId() {
		return appointmentId;
	}
	
	public LocalDate getAppointmentDate() {
		return appointmentDate;
	}
	public void setAppointmentDate(LocalDate appointmentDate) {
		this.appointmentDate = appointmentDate;
	}
	public void setAppointmentId(long appointmentId) {
		this.appointmentId = appointmentId;
	}
	public long getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(long mobileNo) {
		this.mobileNo = mobileNo;
	}
	public Dose getDose() {
		return dose;
	}
	public void setDose(Dose dose) {
		this.dose = dose;
	}
	
	public String getSlot() {
		return slot;
	}
	public void setSlot(String slot) {
		this.slot = slot;
	}
	
	public LocalDate getDateOfBooking() {
		return dateOfBooking;
	}
	public void setDateOfBooking(LocalDate dateOfBooking) {
		this.dateOfBooking = dateOfBooking;
	}
	public String getBookingstatus() {
		return bookingstatus;
	}
	public void setBookingstatus(String bookingstatus) {
		this.bookingstatus = bookingstatus;
	}
	
}
