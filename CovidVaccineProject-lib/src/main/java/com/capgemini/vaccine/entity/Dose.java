package com.capgemini.vaccine.entity;

import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

import org.hibernate.event.internal.DefaultPersistOnFlushEventListener;

import com.capgemini.secure.model.User;

@Entity
public class Dose {
	@Id
	@GeneratedValue
	private long doseId;
	
	boolean dose1status;
	boolean dose2status;
	private LocalDate dose1date;
	private LocalDate dose2date;
	//@OneToOne
	//@JoinColumn(name="")
	//Vaccine vaccine;
	@ManyToOne
	@JoinColumn(name="userId")
	private User user;
	@OneToOne
	@JoinColumn(name="vaccineId")
	private Vaccine vaccine;
	
	
	public Dose() {
		super();
	}
	public Dose(long doseId, boolean dose1status, boolean dose2status, LocalDate dose1date, LocalDate dose2date,
			User user) {
		super();
		this.doseId = doseId;
		this.dose1status = dose1status;
		this.dose2status = dose2status;
		this.dose1date = dose1date;
		this.dose2date = dose2date;
		this.user = user;
	}

	public Vaccine getVaccine() {
		return vaccine;
	}
	public void setVaccine(Vaccine vaccine) {
		this.vaccine = vaccine;
	}
	public long getDoseId() {
		return doseId;
	}
	public void setDoseId(long doseId) {
		this.doseId = doseId;
	}
	public boolean isDose1status() {
		return dose1status;
	}
	public void setDose1status(boolean dose1status) {
		this.dose1status = dose1status;
	}
	public boolean isDose2status() {
		return dose2status;
	}
	public void setDose2status(boolean dose2status) {
		this.dose2status = dose2status;
	}
	public LocalDate getDose1date() {
		return dose1date;
	}
	public void setDose1date(LocalDate dose1date) {
		this.dose1date = dose1date;
	}
	public LocalDate getDose2date() {
		return dose2date;
	}
	public void setDose2date(LocalDate dose2date) {
		this.dose2date = dose2date;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	@Override
	public String toString() {
		return "Dose [doseId=" + doseId + ", dose1status=" + dose1status + ", dose2status=" + dose2status
				+ ", dose1date=" + dose1date + ", dose2date=" + dose2date + ", user=" + user + ", getDoseId()="
				+ getDoseId() + ", isDose1status()=" + isDose1status() + ", isDose2status()=" + isDose2status()
				+ ", getDose1date()=" + getDose1date() + ", getDose2date()=" + getDose2date() + ", getUser()="
				+ getUser() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()="
				+ super.toString() + "]";
	}
		
}
