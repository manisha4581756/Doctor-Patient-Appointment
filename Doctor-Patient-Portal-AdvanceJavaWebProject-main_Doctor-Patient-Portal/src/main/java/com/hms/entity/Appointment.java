package com.hms.entity;
import java.sql.Date;

public class Appointment {

	private int id;
    private int userId;
    private String fullName;
    private String gender;
    private int age;
    private Date appointmentDate;
    private String email;
    private String phone;
    private String diseases;
    private int doctorId;
    private String address;
    private String status;
	
	
	public Appointment() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Appointment( int id, int userId, String fullName, String gender, int age, Date appointmentDate,
			String email, String phone, String diseases, int doctorId, String address, String status) {
		super();
	    this.id = id;
		this.userId = userId;
		this.fullName = fullName;
		this.gender = gender;
		this.age = age;
		this.appointmentDate = appointmentDate;
		this.email = email;
		this.phone = phone;
		this.diseases = diseases;
		this.doctorId = doctorId;
		this.address = address;
		this.status = status;
	}


	 public Appointment(int userId, String fullName, String gender, int age,
             Date appointmentDate, String email, String phone,
             String diseases, int doctorId, String address,
             String status) {

this.userId = userId;
this.fullName = fullName;
this.gender = gender;
this.age = age;
this.appointmentDate = appointmentDate;
this.email = email;
this.phone = phone;
this.diseases = diseases;
this.doctorId = doctorId;
this.address = address;
this.status = status;
}

	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public int getUserId() {
		return userId;
	}


	public void setUserId(int userId) {
		this.userId = userId;
	}


	public String getFullName() {
		return fullName;
	}


	public void setFullName(String fullName) {
		this.fullName = fullName;
	}


	public String getGender() {
		return gender;
	}


	public void setGender(String gender) {
		this.gender = gender;
	}


	public int getAge() {
		return age;
	}


	public void setAge(int age) {
		this.age = age;
	}


	public Date getAppointmentDate() {
		return appointmentDate;
	}


	public void setAppointmentDate(Date appointmentDate) {
		this.appointmentDate = appointmentDate;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getPhone() {
		return phone;
	}


	public void setPhone(String phone) {
		this.phone = phone;
	}


	public String getDiseases() {
		return diseases;
	}


	public void setDiseases(String diseases) {
		this.diseases = diseases;
	}


	public int getDoctorId() {
		return doctorId;
	}


	public void setDoctorId(int doctorId) {
		this.doctorId = doctorId;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}
	
	
	
	
	
	
}
