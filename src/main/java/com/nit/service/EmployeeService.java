package com.nit.service;

import java.util.List;

import com.nit.dto.EmployeeDto;

public interface EmployeeService {
//	for create employee
	EmployeeDto createEmployee(EmployeeDto employeeDto);
	
//	for get by id
	EmployeeDto getEmployeeById(Long employeeId);
//	list of all employee
	List<EmployeeDto>getAllEmployees();
//	update the employee list from id
	EmployeeDto updateEmployee(Long employeeId,EmployeeDto updatedEmployee);
//	delete by id of employee table
	void deleteEmployee(Long employeeId);

}
