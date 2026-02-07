package com.capgemini.vaccine.dto;

import java.time.LocalDate;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.*;
public class AppointmentDto {
	@JsonFormat(pattern = "yyyy-MM-dd")
	@NotNull
	private LocalDate appointmentDate;
	//@Enumerated(EnumType.STRING)
	@NotBlank
	private String slot;
	@NotNull
	private long mobileno;
	private String vaccineName;
	
	@NotBlank
	public String getVaccineName() {
		return vaccineName;
	}

	public void setVaccineName(String vaccineName) {
		this.vaccineName = vaccineName;
	}

	public long getMobileno() {
		return mobileno;
	}
	
	public void setMobileno(long mobileno) {
		this.mobileno = mobileno;
	}
	public long getDoseId() {
		return doseId;
	}
	public void setDoseId(long doseId) {
		this.doseId = doseId;
	}
	private long doseId;{
     }
	public LocalDate getAppointmentDate() {
		return appointmentDate;
	}
	public void setAppointmentDate(LocalDate appointmentDate) {
		this.appointmentDate = appointmentDate;
	}
	public String getSlot() {
		return slot;
	}
	public void setSlot(String slot) {
		this.slot = slot;
	}
	@Override
	public String toString() {
		return "AppointmentDto [appointmentDate=" + appointmentDate + ", slot=" + slot + ", mobileno=" + mobileno
				+ ", doseId=" + doseId + ", getMobileno()=" + getMobileno() + ", getDoseId()=" + getDoseId()
				+ ", getAppointmentDate()=" + getAppointmentDate() + ", getSlot()=" + getSlot() + ", getClass()="
				+ getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
	 
	
}
