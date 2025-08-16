package com.global.jdbc.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import com.global.jdbc.model.Employee;

public class EmployeeMapper implements org.springframework.jdbc.core.RowMapper<Employee>{

	@Override
	public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
		return new Employee(rs.getInt("id") , rs.getString("name") , rs.getDouble("salary"));
	}
}