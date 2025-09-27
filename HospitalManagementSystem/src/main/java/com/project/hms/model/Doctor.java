package com.project.hms.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
@Entity

public class Doctor {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private String gender;
	private int age;
	private String specialization;
	private int exp;
	private double salary;
	
	@OneToMany(mappedBy = "doctor")
	@JsonIgnore
	List<Patient> patient;
	
	
	
	public Doctor() {
		// TODO Auto-generated constructor stub
	}



	public Doctor(int id, String name, String gender, int age, String specialization, int exp, double salary,
			List<Patient> patient) {
		super();
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.age = age;
		this.specialization = specialization;
		this.exp = exp;
		this.salary = salary;
		this.patient = patient;
	}



	public int getId() {
		return id;
	}



	public void setId(int id) {
		this.id = id;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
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



	public String getSpecialization() {
		return specialization;
	}



	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}



	public int getExp() {
		return exp;
	}



	public void setExp(int exp) {
		this.exp = exp;
	}



	public double getSalary() {
		return salary;
	}



	public void setSalary(double salary) {
		this.salary = salary;
	}



	public List<Patient> getPatient() {
		return patient;
	}



	public void setPatient(List<Patient> patient) {
		this.patient = patient;
	}



	@Override
	public String toString() {
		return "Doctor [id=" + id + ", name=" + name + ", gender=" + gender + ", age=" + age + ", specialization="
				+ specialization + ", exp=" + exp + ", salary=" + salary + ", patient=" + patient + "]";
	}
	
	

}
