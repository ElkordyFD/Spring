package com.global.jdbc.repository;

import java.util.List;

import com.global.jdbc.model.Employee;

public interface EmployeeRepo {
	
	int getEmployeesCount();

	List<Employee> findAllEmployees();
	
	Employee getEmployee(int id);
	
	Employee getEmployeeWithNameAndSalary(String name, double salary);

	int insert(Employee employee);
	
	int update(Employee employee);
	
	int delete(int id);
}
