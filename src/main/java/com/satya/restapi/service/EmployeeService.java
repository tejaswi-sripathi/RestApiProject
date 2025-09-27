package com.satya.restapi.service;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.satya.restapi.exceptionhandling.EmployeeNotFoundException;
import com.satya.restapi.exceptionhandling.IllegalDeptArgumentException;
import com.satya.restapi.exceptionhandling.IllegalGenderArgumentException;
import com.satya.restapi.model.EmployeeModel;
import com.satya.restapi.repository.EmployeeRepository;


@Service
public class EmployeeService {

	@Autowired
	EmployeeRepository employeeRepository;

	public EmployeeModel saveEmployeeData(EmployeeModel employeeModel) {
		// 1️⃣ Department validation (HR / Developer / Test)
        String dept = employeeModel.getDept();
        if (!isValidDept(dept)) {
            throw new IllegalDeptArgumentException("Dept is invalid: " + dept);
        }

        // 2️⃣ Capitalize first letter of department
        employeeModel.setDept(capitalize(dept));

        // 3️⃣ Bonus logic: salary > 30k -> 10% bonus
        Double salary = employeeModel.getSalary();
        Double bonus = (salary > 30000) ? salary * 0.10 : 0;
        employeeModel.setBonus(bonus);

        // 4️⃣ PF calculation: 5% of salary
        Double pf = salary * 0.05;
        employeeModel.setPf(pf);

        // 5️⃣ Tax calculation: 30% of salary
        Double tax = salary * 0.30;
        employeeModel.setTax(tax);

        // 6️⃣ Gender normalization (M / F)
        String gender = employeeModel.getGender();
        if (gender != null) {
            gender = gender.trim().toLowerCase();
            if (gender.equals("male") || gender.equals("m")) {
                employeeModel.setGender("M");
            } else if (gender.equals("female") || gender.equals("f")) {
                employeeModel.setGender("F");
            } else {
                throw new IllegalGenderArgumentException("Invalid gender: " + gender);
            }
        }

        // 7️⃣ Save to object

        // Return the processed object
        return employeeRepository.save(employeeModel);
    }

    // ✅ Helper: validate department
    private boolean isValidDept(String dept) {
        if (dept == null) return false;
        String d = dept.trim().toLowerCase();
        return d.equals("hr") || d.equals("dev") || d.equals("test");
    }

    // ✅ Helper: capitalize first letter
    private String capitalize(String str) {
        if (str == null || str.isEmpty()) return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase(); 
    }

	public List<EmployeeModel> getAllEmployees() {
		// TODO Auto-generated method stub
		List<EmployeeModel> allemployees =  employeeRepository.findAll();
		return allemployees;
	}

	public EmployeeModel getById(Long id) {
		// TODO Auto-generated method stub
     Optional<EmployeeModel>  optionalEmployee = employeeRepository.findById(id);
      return optionalEmployee.orElseThrow(() -> new EmployeeNotFoundException("the employee with id " + id + " is not found"));
		
	}

	public void deleteById(Long id) {
		// TODO Auto-generated method stub
		if(employeeRepository.existsById(id))
		{
			employeeRepository.deleteById(id);
		}
		else
		{
			throw new EmployeeNotFoundException("the employee with id "+ id + " is not available");
		}
		
	}

	public EmployeeModel updateEmployeeById(Long id, EmployeeModel updatedEmployeeDetails) {
		
		//based on the id get the body
  Optional<EmployeeModel> employee = employeeRepository.findById(id);
   EmployeeModel  existingEmployee  = employee.orElseThrow(() -> new EmployeeNotFoundException("the Employee with id "+ id + " not found"));
   
   //update the existing employee with updated details
   existingEmployee.setName(updatedEmployeeDetails.getName());
   existingEmployee.setGender(updatedEmployeeDetails.getGender());
   existingEmployee.setSalary(updatedEmployeeDetails.getSalary());
   existingEmployee.setDept(updatedEmployeeDetails.getDept());
   
	// save the data and return to	controller layer
   return employeeRepository.save(existingEmployee);
	}
	public EmployeeModel updateSpecificDetails(Long id , Map<String, Object> updatedEmpdetails) {
		//based on id get the existing employee
		 Optional<EmployeeModel> employee = employeeRepository.findById(id);
		   EmployeeModel  existingEmployeeDetails  = employee.orElseThrow(() -> new EmployeeNotFoundException("the Employee with id "+ id + " not found"));
		//update the existing employee details with new details
		   updatedEmpdetails.forEach((k,v) ->
		   {
			  switch (k) {
			case "name": 
				existingEmployeeDetails.setName((String)v);
				break;
			case "gender": 
				existingEmployeeDetails.setGender((String)v);
				break;
			case "dept": 
				existingEmployeeDetails.setDept((String)v);
				break;
			case "salary": 
			    existingEmployeeDetails.setSalary(Double.parseDouble(v.toString())); 
			    break;
			default:
				throw new IllegalArgumentException("Unexpected value: " + k);
			} 
		   }
				   );
		   //save the data and return to controller layer
		   return employeeRepository.save(existingEmployeeDetails);
	}
//save bulk employees
	public List<EmployeeModel> bulkEmployeeSaving(List<EmployeeModel> employee) {
		 return employeeRepository.saveAll(employee);		
	}
//count of all employees
	public Long countofAllEmployees() {
		return employeeRepository.count();	
	}
//delete all records
	public void deleteEmployeesAll() {
     employeeRepository.deleteAll();		
	}
	
}



