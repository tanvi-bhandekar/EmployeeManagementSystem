package com;

import javax.persistence.Entity;

import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Positive;

@Entity
@Table(name = "employee_info")
public class Employee {
	
	@Id
	private int  id;
	@NotBlank(message ="name cant be blank ")
	private String name;
	@Email(message = "Invalid Email Format")
	@NotBlank(message = "Email cant be blank")
	private String email;
	@NotBlank(message = "Gender cant be blank")
	private String gender;
	@Positive(message = "Salary must be Positive ")
	private double salary;
	@NotBlank(message = "Department cant be blank")
	private String department;
	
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
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", email=" + email + ", salary=" + salary + ", department="
				+ department + "]";
	}
		

}
