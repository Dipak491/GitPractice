package com.ems.service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Service;

import com.ems.dto.EmployeeRequest;
import com.ems.model.Employee;

@Service
public class EmployeeService {

	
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
		return emp;
	}
	
	
}
