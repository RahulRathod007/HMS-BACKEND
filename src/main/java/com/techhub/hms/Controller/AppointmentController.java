//package com.techhub.hms.Controller;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.techhub.hms.Exception.patientsNotFoundException;
//import com.techhub.hms.Models.Appointment;
//import com.techhub.hms.Models.Doctor;
//import com.techhub.hms.Models.Patients;
//import com.techhub.hms.Services.AppointmentService;
//
//@CrossOrigin(origins = "http://localhost:5173")
//@RestController
//public class AppointmentController {
//	@Autowired
//	AppointmentService AppointmentS;
//
//	@PostMapping("/createAppointment")
//	public String createAppointment(@RequestBody Appointment appointmentS) {
//		boolean b = AppointmentS.isAddAppointment(appointmentS);
//		if (b) {
//			return "AppointmentS Added Succefully";
//		} else {
//			return "AppointmentS Not Added";
//		}
//
//	}
//
//	@GetMapping("/getAllAppointments")
//	public List<Appointment> showAppointment() {
//		List<Appointment> list = AppointmentS.getAllAppointment();
//		if (list.size() != 0) {
//			return list;
//		} else {
//			throw new patientsNotFoundException("Data Not Avilable in Database");
//		}
//
//	}
//
//	@PutMapping("updateAppointments/{id}")
//	public String updateAppointment(@PathVariable int id, @RequestBody Appointment appointment) {
//		boolean isupdate = AppointmentS.isupdate(id, appointment);
//		return isupdate ? "Appointment updated successfully!" : "Appointment update failed!";
//
//	}
//
//}


package com.techhub.hms.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.techhub.hms.Exception.patientsNotFoundException;
import com.techhub.hms.Models.Appointment;
import com.techhub.hms.Services.AppointmentService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class AppointmentController {
    
    @Autowired
    AppointmentService AppointmentS;
    
    @PostMapping("/createAppointment")
    public ResponseEntity<String> createAppointment(@RequestBody Appointment appointment) {
        try {
            boolean isAdded = AppointmentS.isAddAppointment(appointment);
            if (isAdded) {
                return ResponseEntity.ok("Appointment Added Successfully");
            } else {
                return ResponseEntity.badRequest().body("Appointment Not Added");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error: " + e.getMessage());
        }
    }
    
    @GetMapping("/getAllAppointments")
    public ResponseEntity<List<Appointment>> showAppointment() {
        try {
            List<Appointment> list = AppointmentS.getAllAppointment();
            if (list != null && !list.isEmpty()) {
                return ResponseEntity.ok(list);
            } else {
                throw new patientsNotFoundException("No appointments available in database");
            }
        } catch (Exception e) {
            throw new patientsNotFoundException("Error fetching appointments: " + e.getMessage());
        }
    }
    
    @PutMapping("/updateAppointments/{id}")
    public ResponseEntity<String> updateAppointment(
            @PathVariable int id, 
            @RequestBody Appointment appointment) {
        try {
            // ✅ CRITICAL FIX: Get existing appointment first
            Appointment existingAppointment = AppointmentS.getAppointmentById(id);
            
            if (existingAppointment == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Appointment not found with ID: " + id);
            }
            
            // ✅ Preserve patient_id and doctor_id from existing record
            appointment.setAppointmentId(id);
            appointment.setPatientId(existingAppointment.getPatientId());
            appointment.setDoctorId(existingAppointment.getDoctorId());
            
            // ✅ Only update safe fields (date, time, status)
            boolean isUpdated = AppointmentS.isupdate(id, appointment);
            
            if (isUpdated) {
                return ResponseEntity.ok("Appointment updated successfully!");
            } else {
                return ResponseEntity.badRequest().body("Appointment update failed!");
            }
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error updating appointment: " + e.getMessage());
        }
    }
}