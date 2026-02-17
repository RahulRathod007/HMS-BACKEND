//package com.techhub.hms.Models;
//
//import lombok.Data;
//
//@Data
//public class LoginRequest {
//	private String username;
//	private String password;
//	private String role;
//}


package com.techhub.hms.Models;

import lombok.Data;

@Data
public class LoginRequest {
	private String username;  // For receptionist
	private String email;     // For patient and doctor
	private String password;  // For receptionist, mobile for patient, contact for doctor
	private String role;
}