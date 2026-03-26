package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dao.EmployeeRepo;
import com.example.demo.model.Employee;

@RestController
public class EmployeeController {

	@Autowired
	EmployeeRepo empRepo;

	@GetMapping("/getEmp")
	public Employee getDummyObj() {
		System.out.println("EmployeeController.getDummyObj()");
		Employee e = new Employee(1, "Dummy", "CS", "NOIDA");
		return e;
	}

	@GetMapping("/getAllEmp")
	public List<Employee> getAllEmp() {
		System.out.println("EmployeeController.getAllEmp()");
		return empRepo.findAll();
	}

	@PostMapping("/createEmp")
	public Employee createEmployee(@RequestBody Employee employee) {

		empRepo.save(employee);
		System.out.println("EmployeeController.createEmployee()");
		return employee;

	}

}
