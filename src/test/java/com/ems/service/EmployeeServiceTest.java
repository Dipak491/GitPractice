package com.ems.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.ems.dto.EmployeeRequest;
import com.ems.model.Employee;

public class EmployeeServiceTest {

	private EmployeeService employeeService;
	
	@BeforeEach
	public void setup() {
		employeeService = new EmployeeService();
	}
	
	@Test
	public void testEmployee()
	{
		EmployeeRequest request = new EmployeeRequest();
		request.setName("JOhn");
		request.setDepartment("Computers");
		request.setSalary(30000);
		
		Employee emp = employeeService.addEmployee(request);
		
		assertNotNull(emp);
		assertEquals("JOhn", emp.getName());
		assertEquals("Computers", emp.getDepartment());
		assertEquals(30000, emp.getSalary());
		
		
	}
}
