
package com.hms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.hms.entity.Doctor;
//
public class DoctorDAO {
//
   private Connection conn;

    public DoctorDAO(Connection conn) {
       this.conn = conn;
    }

    // ================= REGISTER DOCTOR =================
    public boolean registerDoctor(Doctor doctor) {

        boolean f = false;

        try {
            String sql = "INSERT INTO doctor(full_name, dob, qualification, specialist, email, password, phone) "
                       + "VALUES (?,?,?,?,?,?,?)";

            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, doctor.getFullName());

            if (doctor.getDateOfBirth() != null) {
                pstmt.setDate(2, doctor.getDateOfBirth());
            } else {
                pstmt.setNull(2, java.sql.Types.DATE);
            }


            pstmt.setString(3, doctor.getQualification());
            pstmt.setString(4, doctor.getSpecialist());
            pstmt.setString(5, doctor.getEmail());
            pstmt.setString(6, doctor.getPassword());
            pstmt.setString(7, doctor.getPhone());

            pstmt.executeUpdate();
            f = true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return f;
    }


   // ================= GET ALL DOCTORS =================
   public List<Doctor> getAllDoctor() {

        List<Doctor> docList = new ArrayList<>();

       try {
            String sql = "SELECT * FROM doctor ORDER BY id DESC";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
           while (rs.next()) {
               Doctor doctor = new Doctor();
                doctor.setId(rs.getInt("id"));
                doctor.setFullName(rs.getString("full_name"));
                doctor.setDateOfBirth(rs.getDate("dob"));
                doctor.setQualification(rs.getString("qualification"));
                doctor.setSpecialist(rs.getString("specialist"));
                doctor.setEmail(rs.getString("email"));
                doctor.setPassword(rs.getString("password"));
                doctor.setPhone(rs.getString("phone"));


               docList.add(doctor);
           }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return docList;
    }

    // ================= GET DOCTOR BY ID =================
    public Doctor getDoctorById(int id) {

        Doctor doctor = null;

        try {
            String sql = "SELECT * FROM doctor WHERE id=?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                doctor = new Doctor();
                doctor.setId(rs.getInt("id"));
                doctor.setFullName(rs.getString("full_name"));
                doctor.setDateOfBirth(rs.getDate("dob"));
                doctor.setQualification(rs.getString("qualification"));
                doctor.setSpecialist(rs.getString("specialist"));
                doctor.setEmail(rs.getString("email"));
                doctor.setPassword(rs.getString("password"));
                doctor.setPhone(rs.getString("phone"));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return doctor;
    }

//    // ================= UPDATE DOCTOR =================
    public boolean updateDoctor(Doctor doctor) {

        boolean f = false;

        try {
            String sql = "UPDATE doctor SET full_name=?, dob=?, qualification=?, specialist=?, email=?, phone=? WHERE id=?";

            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, doctor.getFullName());
            pstmt.setDate(2, doctor.getDateOfBirth());

            pstmt.setString(3, doctor.getQualification());
            pstmt.setString(4, doctor.getSpecialist());
            pstmt.setString(5, doctor.getEmail());
            pstmt.setString(6, doctor.getPhone());
            pstmt.setInt(7, doctor.getId());

            pstmt.executeUpdate();
            f = true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return f;
    }
//
//    // ================= DELETE DOCTOR =================
    public boolean deleteDoctorById(int id) {

        boolean f = false;

        try {
            String sql = "DELETE FROM doctor WHERE id=?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);

            pstmt.executeUpdate();
            f = true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return f;
    }
//
//    // ================= DOCTOR LOGIN =================
    public Doctor loginDoctor(String email, String password) {

        Doctor doctor = null;

        try {
            String sql = "SELECT * FROM doctor WHERE email=? AND password=?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, email);
            pstmt.setString(2, password);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                doctor = new Doctor();
                doctor.setId(rs.getInt("id"));
                doctor.setFullName(rs.getString("full_name"));
                doctor.setDateOfBirth(rs.getDate("dob"));
                doctor.setQualification(rs.getString("qualification"));
                doctor.setSpecialist(rs.getString("specialist"));
                doctor.setEmail(rs.getString("email"));
                doctor.setPassword(rs.getString("password"));
                doctor.setPhone(rs.getString("phone"));


            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return doctor;
    }
//    
////  check old password
 	public boolean checkOldPassword(int doctor_id, String oldPassword) {
 
 		boolean f = false;
 
 		try {
 
 			String sql = "select * from doctor where id=? and password=?";
 			PreparedStatement pstmt = this.conn.prepareStatement(sql);
 			pstmt.setInt(1, doctor_id);
 			pstmt.setString(2, oldPassword);
 
 			ResultSet resultSet = pstmt.executeQuery();
 
 			while (resultSet.next()) {
 				f = true;
 			}
 
 		} catch (Exception e) {
 			e.printStackTrace();
 		}
 
 		return f;
 	}
 	
 	
 // change password
 	public boolean changePassword(int doctor_id, String newPassword) {
 
 		boolean f = false;
 
 		try {
 
 			String sql = "update doctor set password=? where id=?";
 			PreparedStatement pstmt = this.conn.prepareStatement(sql);
 			pstmt.setString(1, newPassword);
 			pstmt.setInt(2, doctor_id);
 
 			pstmt.executeUpdate();
 
 			f = true;
 
 		} catch (Exception e) {
 			e.printStackTrace();
 		}
 
 		return f;
 	}
 	
 
 
 	// Count total Appointment Number
 	public int countTotalAppointment() {
 
 		int i = 0;
 
 		try {
 
 			String sql = "SELECT COUNT(*) FROM appointment";
 			PreparedStatement pstmt = this.conn.prepareStatement(sql);
 			ResultSet rs = pstmt.executeQuery();
 			if (rs.next()) {
 			    i = rs.getInt(1);
 			}

 
 		} catch (Exception e) {
 			e.printStackTrace();
 		}
 
 		return i;
 	}
 	
 
 
 	// Count total number of Appointment for a specific doctor
 	public int countTotalAppointmentByDoctorId(int doctor_id) {
 
 		int i = 0;
 
 		try {
 
 			String sql = "SELECT COUNT(*) FROM appointment WHERE doctor_id=?";
 			PreparedStatement pstmt = this.conn.prepareStatement(sql);
 			pstmt.setInt(1, doctor_id);
 
// 			ResultSet resultSet = pstmt.executeQuery();
 			ResultSet rs = pstmt.executeQuery();
 			if (rs.next()) {
 			    i = rs.getInt(1);
 			}
 
 		} catch (Exception e) {
 			e.printStackTrace();
 		}
// 		
// 		try {
// 		    DoctorDAO docDAO = new DoctorDAO(DBConnection.getConn());
// 		    totalNumberOfDoctor = docDAO.countTotalDoctor();
//
// 		    if (currentLoginDoctor != null) {
// 		        AppointmentDAO appDAO = new AppointmentDAO(DBConnection.getConn());
// 		        // ✅ use count method instead of fetching all appointments
// 		        totalAppointments = appDAO.countTotalAppointmentByDoctorId(currentLoginDoctor.getId());
// 		    }
// 		} catch (Exception e) {
// 		    e.printStackTrace();
// 		}
// 
 		return i;
 	}
 
 	// Count total User Number
 	public int countTotalUser() {
 
 		int i = 0;
 
 		try {
 
 			String sql = "SELECT COUNT(*) FROM user_details";
 			PreparedStatement pstmt = this.conn.prepareStatement(sql);
 
 			ResultSet resultSet = pstmt.executeQuery();
 			while (resultSet.next()) {
 
 				i++;
 			}
 
 		} catch (Exception e) {
 			e.printStackTrace();
 		}
 
 		return i;
 	}
 
 	// Count total Specialist Number
 	public int countTotalSpecialist() {
 
 		int i = 0;
 
 		try {
 
 			String sql = "SELECT COUNT(*) FROM specialist";
 			PreparedStatement pstmt = this.conn.prepareStatement(sql);
 
 			ResultSet resultSet = pstmt.executeQuery();
 			while (resultSet.next()) {
 
 				i++;
 			}
 
 		} catch (Exception e) {
 			e.printStackTrace();
 		}
 
 		return i;
 	}
 

    // ================= COUNT TOTAL DOCTORS =================
    public int countTotalDoctor() {

        int count = 0;

        try {
            String sql = "SELECT COUNT(*) FROM doctor";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }
    
 // edit doctor profile in doctor panel edit profile
 	public boolean editDoctorProfile(Doctor doctor) {
 
 		boolean f = false;
 
 		try {
 
 			//String sql = "update doctor set fullName=?,dateOfBirth=?,qualification=?,specialist=?,email=?,phone=?,password=? where id=?";
 			String sql = "update doctor set full_name=?,dob=?,qualification=?,specialist=?,email=?,password=?, phone=? where id=?";
 
 			PreparedStatement pstmt = this.conn.prepareStatement(sql);
 			pstmt.setString(1, doctor.getFullName());
 			pstmt.setDate(2, doctor.getDateOfBirth());
 			pstmt.setString(3, doctor.getQualification());
 			pstmt.setString(4, doctor.getSpecialist());
 			pstmt.setString(5, doctor.getEmail());
 			
 			pstmt.setString(6, doctor.getPassword());
 			pstmt.setString(7, doctor.getPhone());
 			// need to set id also for update
 			pstmt.setInt(8, doctor.getId());
 
 			pstmt.executeUpdate();
 			// if query updated or all okay than
 			f = true;
 
 		} catch (Exception e) {
 			e.printStackTrace();
 		}
 
 		return f;
 	}
 
}






