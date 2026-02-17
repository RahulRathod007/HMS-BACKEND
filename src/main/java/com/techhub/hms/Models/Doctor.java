//package com.techhub.hms.Models;
//
//import lombok.Data;
//
//@Data
//public class Doctor {
//	private int doctorid;
//	private String name;
//	private String specialization;
//	private String contact;
//	private String availability;
//}


package com.techhub.hms.Models;

import lombok.Data;

@Data
public class Doctor {
	private int doctorid;
	private String name;
	private String specialization;
	private String contact;
	private String availability;
	private String email;  // ADD THIS FIELD
}