package com.satya.restapi.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class EmployeeModel {
	@Id
    @GeneratedValue(strategy = GenerationType.AUTO)
private Long id;
	
@NotBlank(message = "Name cannot be blank")  // null 
@Size(min = 2, max = 50, message = "Name should be between 2 and 50 characters")
private String name;

@NotNull(message = "Salary is required")
@Positive(message = "Salary must be greater than 0")
private Double salary;

@NotBlank(message = "Gender cannot be blank")
private String gender;

@NotBlank(message = "Department cannot be blank")
private String dept;

@NotNull(message = "Bonus cannot be null")
@Min(value = 0, message = "Bonus cannot be negative")
private Double bonus;

@NotNull(message = "PF cannot be null")
@Min(value = 0, message = "PF cannot be negative")
private Double pf;

@NotNull(message = "Tax cannot be null")
@Min(value = 0, message = "Tax cannot be negative")
private Double tax;
}
