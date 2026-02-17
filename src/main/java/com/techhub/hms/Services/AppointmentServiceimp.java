//package com.techhub.hms.Services;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.techhub.hms.Models.Appointment;
//import com.techhub.hms.Repository.AppointmentRepo;
//
//@Service
//public class AppointmentServiceimp implements AppointmentService {
//	@Autowired
//	AppointmentRepo appointmentrepo;
//
//	@Override
//	public boolean isAddAppointment(Appointment appointment) {
//		// TODO Auto-generated method stub
//		return appointmentrepo.isAddAppointment(appointment);
//	}
//
//	@Override
//	public List<Appointment> getAllAppointment() {
//		// TODO Auto-generated method stub
//		return appointmentrepo.getAllAppointment();
//	}
//
//	@Override
//	public boolean isupdate(int id, Appointment appointment) {
//		// TODO Auto-generated method stub
//		return appointmentrepo.isupdate(id, appointment);
//	}
//
//}


package com.techhub.hms.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.techhub.hms.Models.Appointment;
import com.techhub.hms.Repository.AppointmentRepo;

@Service
public class AppointmentServiceimp implements AppointmentService {
    
    @Autowired
    AppointmentRepo appointmentRepo;
    
    @Override
    public boolean isAddAppointment(Appointment appointment) {
        return appointmentRepo.isAddAppointment(appointment);
    }
    
    @Override
    public List<Appointment> getAllAppointment() {
        return appointmentRepo.getAllAppointment();
    }
    
    @Override
    public boolean isupdate(int id, Appointment appointment) {
        return appointmentRepo.isupdate(id, appointment);
    }
    
    // ✅ ADD THIS METHOD
    @Override
    public Appointment getAppointmentById(int id) {
        return appointmentRepo.getAppointmentById(id);
    }
}