package com.global.jdbc.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Component;

import com.global.jdbc.mapper.EmployeeMapper;
import com.global.jdbc.model.Employee;

@Component
@Qualifier("EmployeeNamedParamaterJDBCRepo")
public class EmployeeNamedParamaterJDBCRepo implements EmployeeRepo {

	@Autowired
	private NamedParameterJdbcTemplate DB;
	
	@Override
	public int getEmployeesCount() {
		return 0;
	}
	
	@Override
	public List<Employee> findAllEmployees() {
		return null;
	}
	
	@Override
	public Employee getEmployee(int id) {
		return DB.queryForObject(
				"select * from employee where id = :id",
				new MapSqlParameterSource("id",id),
				new EmployeeMapper());
	}
	
	@Override
	public Employee getEmployeeWithNameAndSalary(String name, double salary) {
		String query = "select * from employee where name = : employeeName AND salary = : EmployeeSalary";
		MapSqlParameterSource mapSqlParameterSource = new MapSqlParameterSource();
		mapSqlParameterSource.addValue("employeeName", name);
		mapSqlParameterSource.addValue("EmployeeSalary", salary);
		return DB.queryForObject(query, mapSqlParameterSource, new EmployeeMapper());
	}
	
	@Override
	public int insert(Employee employee) {
	    return DB.update(
	        "INSERT INTO employee (id, name, salary) VALUES (:id, :name, :salary)",
	        new BeanPropertySqlParameterSource(employee)
	    );
	}

	@Override
	public int update(Employee employee) {
	    return DB.update(
	        "UPDATE employee SET name = :name, salary = :salary WHERE id = :id",
	        new BeanPropertySqlParameterSource(employee)
	    );
	}

	@Override
	public int delete(int id) {
	    return 0;
	}




}
