package com.global.jdbc.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.global.jdbc.mapper.EmployeeMapper;
import com.global.jdbc.model.Employee;

@Component
@Qualifier("EmployeeJDBCRepo")
public class EmployeeJDBCRepo implements EmployeeRepo {

	@Autowired
	private JdbcTemplate DB;
	
	@Override
	public int getEmployeesCount() {
		return DB.queryForObject("select count(*) from employee", int.class);
	}
	
	@Override
	public List<Employee> findAllEmployees() {
		return DB.query(
				"select * from employee",
				new EmployeeMapper()
				);
	}
	
	@Override
	public Employee getEmployee(int id) {
		return DB.queryForObject(
				"select * from employee where id = ?",
				new Object [] {id},
				new EmployeeMapper());
	}

	@Override
	public int insert(Employee employee) {
	    return DB.update(
	        "INSERT INTO employee (id, name, salary) VALUES (?, ?, ?)",
	        new Object[] { employee.getId(), employee.getName(), employee.getSalary() }
	    );
	}

	@Override
	public int update(Employee employee) {
	    return DB.update(
	        "UPDATE employee SET name = ?, salary = ? WHERE id = ?",
	        new Object[] { employee.getName(), employee.getSalary(), employee.getId() }
	    );
	}

	@Override
	public int delete(int id) {
	    return DB.update(
	        "DELETE FROM employee WHERE id = ?",
	        new Object[] { id }
	    );
	}

	@Override
	public Employee getEmployeeWithNameAndSalary(String name, double salary) {
		// TODO Auto-generated method stub
		return null;
	}



}
