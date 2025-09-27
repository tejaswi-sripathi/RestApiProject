package com.satya.restapi.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.satya.restapi.model.EmployeeModel;
import com.satya.restapi.service.EmployeeService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/save")
    public ResponseEntity<EmployeeModel> addEmployee(@RequestBody @Valid EmployeeModel employee) {
        // This will process the employee and return the updated object
        EmployeeModel savedEmployee =  employeeService.saveEmployeeData(employee);
        return ResponseEntity.status(HttpStatus.CREATED)
        		              .header("info", "Data Saved Successfully")
        		              .body(savedEmployee);
    }
    
    @GetMapping("/getall")
    public ResponseEntity<List<EmployeeModel>> getEmployees()
    {
      List<EmployeeModel> employees = employeeService.getAllEmployees();
      return ResponseEntity.status(HttpStatus.OK)
    		                .header("info","data retrieved successfully")
    		                .body(employees);
    }
    
    @GetMapping("/greet")
    public String Greeting()
    {
    	return "Welcome to rest Api class...";
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeModel> getEmployeeById(@PathVariable("id") Long id)
    {
    EmployeeModel employee = employeeService.getById(id);
    return ResponseEntity.ok(employee);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployeeById(@PathVariable("id") Long id)
    {
  	employeeService.deleteById(id);
    return ResponseEntity.noContent().build();
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeModel> updateEmployee(@PathVariable("id") Long id, @RequestBody EmployeeModel updatedEmployeeDetails)
    {
    EmployeeModel updateEmployee = employeeService.updateEmployeeById( id, updatedEmployeeDetails);
     return ResponseEntity.status(HttpStatus.OK)
    		              .header("info", "date updated successfully")
    		              .body(updateEmployee);
     
    }
    
    @PatchMapping("/{id}")
    public ResponseEntity<EmployeeModel> updatePartialDetails(@PathVariable("id") Long id ,@RequestBody Map<String, Object> updatedEmpdetails)
    {
    EmployeeModel   employee = employeeService.updateSpecificDetails(id, updatedEmpdetails);
     return ResponseEntity.status(HttpStatus.OK)
    		               .header("info","specific data updated sucessfully")
    		               .body(employee);
    }
    
    @PostMapping("/bulk")
    public ResponseEntity<List<EmployeeModel>> savingAllEmployees(@RequestBody List<EmployeeModel> employee)
    {
    List<EmployeeModel> savedEmployees	= employeeService.bulkEmployeeSaving(employee);
    return ResponseEntity.ok(savedEmployees);
    }
    
    @GetMapping("/count")
    public ResponseEntity<Long> countingOfEmployees()
    {
    Long employeeCount	= employeeService.countofAllEmployees();
    return ResponseEntity.ok(employeeCount);
    }
    
    @DeleteMapping("/deleteAll")
    public ResponseEntity<Void> deletingAllEmployees()
    {
    	employeeService.deleteEmployeesAll();
    	return ResponseEntity.notFound().build();
    }
}
