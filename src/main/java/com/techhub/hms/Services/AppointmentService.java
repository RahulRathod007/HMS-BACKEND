//package com.techhub.hms.Services;
//
//import java.util.List;
//
//import com.techhub.hms.Models.Appointment;
//
//public interface AppointmentService {
//	public boolean isAddAppointment(Appointment appointment);
//
//	public List<Appointment> getAllAppointment();
//
//	public boolean isupdate(int id, Appointment appointment);
//
//}


package com.techhub.hms.Services;

import java.util.List;
import com.techhub.hms.Models.Appointment;

public interface AppointmentService {
    
    boolean isAddAppointment(Appointment appointment);
    
    List<Appointment> getAllAppointment();
    
    boolean isupdate(int id, Appointment appointment);
    
    // ✅ ADD THIS METHOD
    Appointment getAppointmentById(int id);
}