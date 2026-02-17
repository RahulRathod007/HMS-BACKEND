//package com.techhub.hms.Repository;
//
//import java.sql.Date;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.jdbc.core.PreparedStatementSetter;
//import org.springframework.jdbc.core.RowMapper;
//import org.springframework.stereotype.Repository;
//
//import com.techhub.hms.Models.Appointment;
//import com.techhub.hms.Models.Receptionist;
//
//@Repository
//public class AppointmentRepositoryimp implements AppointmentRepo {
//
//	@Autowired
//	JdbcTemplate jdbctemplate;
//
//	@Override
//	public boolean isAddAppointment(Appointment appointment) {
//		int value = jdbctemplate.update("insert into Appointments values('0',?,?,?,?,?)",
//				new PreparedStatementSetter() {
//
//					@Override
//					public void setValues(PreparedStatement ps) throws SQLException {
//						ps.setInt(1, appointment.getPatient_id());
//						ps.setInt(2, appointment.getDoctor_id());
//						ps.setDate(3, appointment.getAppointment_date());
//						ps.setString(4, appointment.getTime());
//						ps.setString(5, appointment.getStatus());
//
//					}
//				});
//		return value > 0 ? true : false;
//	}
//
//	@Override
//	public List<Appointment> getAllAppointment() {
//		List<Appointment> list = jdbctemplate.query("Select * from Appointments", new RowMapper() {
//
//			@Override
//			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
//				Appointment Ap = new Appointment();
//				Ap.setAppointment_id(rs.getInt("appointment_id"));
//				Ap.setPatient_id(rs.getInt("patient_id"));
//				Ap.setDoctor_id(rs.getInt("doctor_id"));
//				Ap.setAppointment_date(rs.getDate("Appointment_date"));
//				Ap.setTime(rs.getString("time"));
//				Ap.setStatus(rs.getString("Status"));
//				return Ap;
//			}
//		});
//		return list;
//	}
//
//	@Override
//	public boolean isupdate(int id, Appointment appointment) {
//		int value = jdbctemplate.update(
//				"UPDATE appointments SET patient_id = ?, doctor_id = ?, appointment_date = ?, time = ?, status = ? WHERE appointment_id = ?",
//				new PreparedStatementSetter() {
//					@Override
//					public void setValues(PreparedStatement ps) throws SQLException {
//						ps.setInt(1, appointment.getPatient_id()); // Set patient_id
//						ps.setInt(2, appointment.getDoctor_id()); // Set doctor_id
//						ps.setDate(3, appointment.getAppointment_date()); // Set appointment_date
//						ps.setString(4, appointment.getTime()); // Set time
//						ps.setString(5, appointment.getStatus()); // Set status
//						ps.setInt(6, id); // Set appointment_id (id passed from method)
//					}
//				});
//		return value > 0 ? true : false; // return true if update was successful
//	}
//
//}


package com.techhub.hms.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.techhub.hms.Models.Appointment;

@Repository
public class AppointmentRepositoryimp implements AppointmentRepo {
    
    @Autowired
    JdbcTemplate jdbcTemplate;
    
    @Override
    public boolean isAddAppointment(Appointment appointment) {
        String sql = "INSERT INTO appointments (patient_id, doctor_id, appointment_date, time, status) VALUES (?, ?, ?, ?, ?)";
        int result = jdbcTemplate.update(sql,
            appointment.getPatientId(),
            appointment.getDoctorId(),
            appointment.getAppointmentDate(),
            appointment.getTime(),
            appointment.getStatus()
        );
        return result > 0;
    }
    
    @Override
    public List<Appointment> getAllAppointment() {
        String sql = "SELECT a.*, p.name as patient_name, d.name as doctor_name " +
                     "FROM appointments a " +
                     "LEFT JOIN patients p ON a.patient_id = p.patient_id " +
                     "LEFT JOIN doctors d ON a.doctor_id = d.doctor_id";
        
        return jdbcTemplate.query(sql, new RowMapper<Appointment>() {
            @Override
            public Appointment mapRow(ResultSet rs, int rowNum) throws SQLException {
                Appointment appointment = new Appointment();
                appointment.setAppointmentId(rs.getInt("appointment_id"));
                appointment.setPatientId(rs.getInt("patient_id"));
                appointment.setDoctorId(rs.getInt("doctor_id"));
                appointment.setAppointmentDate(rs.getString("appointment_date"));
                appointment.setTime(rs.getString("time"));
                appointment.setStatus(rs.getString("status"));
                
                // Set patient and doctor names for display
                appointment.setPatientName(rs.getString("patient_name"));
                appointment.setDoctorName(rs.getString("doctor_name"));
                
                return appointment;
            }
        });
    }
    
    // ✅ ADD THIS METHOD
    @Override
    public Appointment getAppointmentById(int id) {
        String sql = "SELECT * FROM appointments WHERE appointment_id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, new RowMapper<Appointment>() {
                @Override
                public Appointment mapRow(ResultSet rs, int rowNum) throws SQLException {
                    Appointment appointment = new Appointment();
                    appointment.setAppointmentId(rs.getInt("appointment_id"));
                    appointment.setPatientId(rs.getInt("patient_id"));
                    appointment.setDoctorId(rs.getInt("doctor_id"));
                    appointment.setAppointmentDate(rs.getString("appointment_date"));
                    appointment.setTime(rs.getString("time"));
                    appointment.setStatus(rs.getString("status"));
                    return appointment;
                }
            }, id);
        } catch (Exception e) {
            return null;
        }
    }
    
    // ✅ FIXED UPDATE METHOD - Only updates safe fields
    @Override
    public boolean isupdate(int id, Appointment appointment) {
        String sql = "UPDATE appointments SET appointment_date = ?, time = ?, status = ? WHERE appointment_id = ?";
        
        int result = jdbcTemplate.update(sql,
            appointment.getAppointmentDate(),
            appointment.getTime(),
            appointment.getStatus(),
            id
        );
        
        return result > 0;
    }
}