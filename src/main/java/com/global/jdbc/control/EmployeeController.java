package com.global.jdbc.control;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.global.jdbc.model.Employee;
import com.global.jdbc.repository.EmployeeRepo;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
	
	@Autowired
	@Qualifier("EmployeeNamedParamaterJDBCRepo")
	private EmployeeRepo EmpRepo;
	
	@GetMapping("/count")
	public int getCount () {
		return EmpRepo.getEmployeesCount();
	}
	
	@GetMapping("/{id}")
	public Employee findEmployee (@PathVariable int id) {
		return EmpRepo.getEmployee(id);
	}
	
	@GetMapping("/{name}/{salary}")
	public Employee findEmployeeWith (@PathVariable String name, @PathVariable double salary) {
		return EmpRepo.getEmployeeWithNameAndSalary(name, salary);
	}
	
	@GetMapping("")
	public List<Employee> getEmployees () {
		return EmpRepo.findAllEmployees();
	}
}
