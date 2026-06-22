package entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "Patients")
public class Patient {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "patientID")
	private int patientId;
	@Column(name = "name" ,nullable = false)
	private String name;
	@Column(name = "age",nullable = false)
	private int age;
	@Column(name = "gender",nullable = false)
	private String gender;
	@Column(name = "phone",nullable = false ,unique = true)
	private String phone;
	@Column(name = "address",nullable = false)
	private String address;
	
	public Patient() {
		
	}

	public int getPatientId() {
		return patientId;
	}

	public void setPatientId(int id) {
		this.patientId = patientId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	
	
	
}
