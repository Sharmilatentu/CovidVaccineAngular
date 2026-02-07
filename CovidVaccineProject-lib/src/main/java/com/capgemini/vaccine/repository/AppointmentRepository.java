package com.capgemini.vaccine.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.capgemini.vaccine.entity.Appointment;
@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long>{
	@Query(value = "select * from appointment where bookingstatus='BOOKED' or bookingstatus='BOOKED FOR 2nd DOSE'", nativeQuery = true)
     List<Appointment> findAllBookedAppointments();
	
	
	@Query(value = "select * from appointment where bookingstatus='BOOKED' and user_id = :uid ", nativeQuery = true)
    List<Appointment> checkForBookedAppointments(@Param("uid") long userId);
}
