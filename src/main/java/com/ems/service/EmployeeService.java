package com.ems.service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import org.hibernate.validator.internal.util.logging.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

import com.ems.dto.EmployeeRequest;
import com.ems.model.Employee;

@Service
public class EmployeeService {

	
	private static final Logger logger = org.slf4j.LoggerFactory.getLogger(EmployeeService.class);
	
	private List<Employee>employees = new ArrayList<>();
	private AtomicInteger idCounter = new AtomicInteger(1);
	
	public Employee addEmployee(EmployeeRequest request)
	{
		Employee emp = new Employee();
		emp.setId(idCounter.getAndIncrement());
		emp.setName(request.getName());
		emp.setDepartment(request.getDepartment());
		emp.setSalary(request.getSalary());
		
		employees.add(emp);
		
		logger.info("Employee added: {} (ID: {})", emp.getName(), emp.getId());
		return emp;
	}
	
	
}
