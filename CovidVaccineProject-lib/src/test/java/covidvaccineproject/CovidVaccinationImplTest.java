///*
//*/
//package covidvaccineproject;
//
//
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.mockito.Mockito.when;
//
//import java.util.Optional;
//
//import org.junit.jupiter.api.Test;
//import org.junit.runner.RunWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.Mockito;
//import org.mockito.junit.MockitoJUnitRunner;
//
//import com.capgemini.secure.model.User;
//import com.capgemini.secure.repository.UserRepository;
//import com.capgemini.vaccine.entity.Appointment;
//import com.capgemini.vaccine.entity.Dose;
//import com.capgemini.vaccine.service.AppointmentServiceImpl;
//import com.capgemini.vaccine.service.DoseServiceImpl;
//import com.capgemini.vaccine.service.VaccineServiceImpl;
//import com.capgemini.vaccine.repository.AppointmentRepository;
//import com.capgemini.vaccine.repository.DoseRepository;
//import com.capgemini.vaccine.repository.VaccineRepository;
//
//@RunWith(MockitoJUnitRunner.class)
//public class CovidVaccinationImplTest{
//          
//     @InjectMocks
//     private AppointmentServiceImpl appointmentService;
//     
//     @InjectMocks
//     private DoseServiceImpl doseService;
//     
//     @InjectMocks
//     private VaccineServiceImpl vaccineService;
//     
//     @Mock
//     private AppointmentRepository appointmentRepository;
//     
//     @Mock
//     private DoseRepository doseRepository;
//     
//     @Mock
//     private VaccineRepository vaccineRepository;
//     
//     @Mock
//     private UserRepository userRepository;
//     
//     
//     
//@Test
//public void testAppointments() {
//     User testUser = new User();
//     testUser.setId(1);
//     testUser.setUsername("sampleusr");
//     testUser.setPincode("523001");
//     testUser.setCity("Banglore");
//     testUser.setState("Karnataka");
//     testUser.setPassword("XYZ");
//     testUser.setGender("female");
//     testUser.setRole("emp");
//     Mockito.when(userRepository.findById(1)).
//       thenReturn(Optional.of(testUser));
//     
//     
//     Dose dose = new Dose();
//     dose.setDoseId(123456);
//     dose.setDose1date(null);
//     dose.setDose1status(false);
//     dose.setDose2date(null);
//     dose.setDose2status(true);
//     dose.setUser(testUser);
//Mockito.when(doseRepository.findById(Long.valueOf(123456))).
//     thenReturn(Optional.of(dose));
//assertEquals(doseService.getDose("Samplrusr"),dose);
//       
//     Appointment appointment = new Appointment();
//     appointment.setUser(testUser);
//     appointment.setDose(dose);
//     appointment.setAppointmentId(2);
//     appointment.setMobileNo(0);
//    appointment.setDateOfBooking(null);
//    appointment.setSlot(null);
//     appointment.setBookingstatus(null);
//     appointment.setAppointmentDate(null);
//Mockito.when(appointmentRepository.findById(Long.valueOf(123456))).
//     thenReturn(Optional.of(appointment));
//assertEquals(appointmentService.getAppointment(2),appointment);
//     
//}
//     
//}
