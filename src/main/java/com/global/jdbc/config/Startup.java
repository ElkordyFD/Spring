/*
 * package com.global.jdbc.config;
 * 
 * import org.springframework.beans.factory.annotation.Autowired; import
 * org.springframework.boot.CommandLineRunner; import
 * org.springframework.jdbc.core.JdbcTemplate;
 * 
 * import com.global.jdbc.model.Employee; import
 * com.global.jdbc.repository.EmployeeRepo;
 * 
 * public class Startup implements CommandLineRunner {
 * 
 * @Autowired private JdbcTemplate jdbcTmp;
 * 
 * @Autowired private EmployeeRepo employeeRepo;
 * 
 * @Override public void run(String... args) throws Exception {
 * jdbcTmp.execute("Drop table if exists employees"); jdbcTmp.
 * execute("create table employees(id serial , name varchar(255), salary numeric(15,2))"
 * );
 * 
 * if (employeeRepo.getEmployeesCount() == 0) { employeeRepo.insert(new
 * Employee(20,"Ezz",25000)); employeeRepo.insert(new
 * Employee(15,"Malek",15000)); employeeRepo.insert(new
 * Employee(25,"Osama",20000)); }
 * 
 * }
 * 
 * }
 */