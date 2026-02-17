//package com.techhub.hms.Services;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.techhub.hms.Models.LoginRequest;
//import com.techhub.hms.Repository.DoctorRepository;
//import com.techhub.hms.Repository.ReceptionistRepository;
//import com.techhub.hms.Repository.patientsRepository;
//
//@Service
//public class loginServiceImpl {
//	@Autowired
//	private patientsRepository patientRepo;
//
//	@Autowired
//	private ReceptionistRepository receptionistRepo;
//
//	@Autowired
//	private DoctorRepository doctorRepo;
//
//	public Object loginUser(LoginRequest request) {
//		String role = request.getRole().toLowerCase();
//		String username = request.getUsername();
//		String password = request.getPassword();
//		switch (role) {
//		case "receptionist":
//			return receptionistRepo.findByUsernameAndPassword(username, password)
//					.orElseThrow(() -> new RuntimeException("Invalid receptionist credentials"));
//
//		case "doctor":
//			return doctorRepo.findByNameAndContact(username, password)
//					.orElseThrow(() -> new RuntimeException("Invalid doctor credentials"));
//
//		case "patient":
//			return patientRepo.findByNameAndMobile(username, password)
//					.orElseThrow(() -> new RuntimeException("Invalid patient credentials"));
//
//		default:
//			throw new RuntimeException("Invalid role specified");
//		}
//
//	}
//
//}



package com.techhub.hms.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.techhub.hms.Models.LoginRequest;
import com.techhub.hms.Repository.DoctorRepository;
import com.techhub.hms.Repository.ReceptionistRepository;
import com.techhub.hms.Repository.patientsRepository;

@Service
public class loginServiceImpl {
	@Autowired
	private patientsRepository patientRepo;
	@Autowired
	private ReceptionistRepository receptionistRepo;
	@Autowired
	private DoctorRepository doctorRepo;

	public Object loginUser(LoginRequest request) {
		String role = request.getRole().toLowerCase();
		
		switch (role) {
		case "receptionist":
			String username = request.getUsername();
			String password = request.getPassword();
			return receptionistRepo.findByUsernameAndPassword(username, password)
					.orElseThrow(() -> new RuntimeException("Invalid receptionist credentials"));
		
		case "doctor":
			String doctorEmail = request.getEmail();
			String contact = request.getPassword();
			return doctorRepo.findByEmailAndContact(doctorEmail, contact)
					.orElseThrow(() -> new RuntimeException("Invalid doctor credentials"));
		
		case "patient":
			String patientEmail = request.getEmail();
			String mobile = request.getPassword();
			return patientRepo.findByEmailAndMobile(patientEmail, mobile)
					.orElseThrow(() -> new RuntimeException("Invalid patient credentials"));
		
		default:
			throw new RuntimeException("Invalid role specified");
		}
	}
}