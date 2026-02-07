//package com.capgemini.vaccine.util;
//
//import java.time.LocalDate;
//import java.util.ArrayList;
//import java.util.List;
//
//import org.springframework.security.access.event.PublicInvocationEvent;
//
//import com.capgemini.secure.model.User;
//import com.capgemini.vaccine.dto.AppointmentDto;
//import com.capgemini.vaccine.entity.Appointment;
//import com.capgemini.vaccine.entity.Dose;
//import com.fasterxml.jackson.databind.introspect.TypeResolutionContext.Empty;
//
//public class AppointmentUtil {
//	//public Appointment toAppDetails(Appointment app) {
//		//return new Appointment(app.getAppointmentDate(), app.getMobileNo(), app.getUser(), app.getDose(), app.getDateOfBooking(),
//				//app.getSlot(), app.isBookingstatus());
//	  // }
//		public List<Appointment> toAppDetails(List<Appointment>appList){
//			List<Appointment>appDetails=new ArrayList();
//			
//			for(Appointment app:appList)
//			appDetails.add(toAppDetails(app));
//			
//    return appDetails;
//    }
//
//}
