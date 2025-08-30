package com.kursaddcinar.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.kursaddcinar.model.Employee;
import com.kursaddcinar.model.UpdateEmployeeRequest;

@Repository
public class EmployeeRepository {
	
	@Autowired
	private List<Employee> employeeList;
	
	public List<Employee> getAllEmployeeList(){
		
		return employeeList;
	}
	
	public Employee getEmployeeById(String Id)	{
		Employee findEmployee = null;
		for(Employee empoloyee : employeeList)
		{
			if(	Id.equals(empoloyee.getId())	)
			{
				findEmployee = empoloyee;
				break;
			}
		}
		return findEmployee;
	}
	
	
	public List<Employee> getEmployeeWithParams(String firstName,String lastName)
	{
		List<Employee> employeeWithParams = new ArrayList<>();
		if(firstName == null && lastName == null)
		{
			return employeeList;
		}
		
		for(Employee employee : employeeList)
		{
			if(firstName!=null	&& lastName!=null)
			{
				if(employee.getFirstName().equalsIgnoreCase(firstName) && employee.getLastName().equalsIgnoreCase(lastName))
				{
					employeeWithParams.add(employee);
				}
			}
			
			if(firstName!=null	&& lastName==null)
			{
				if(employee.getFirstName().equalsIgnoreCase(firstName) )
				{
					employeeWithParams.add(employee);
				}
			}
			
			if(firstName==null	&& lastName!=null)
			{
				if(employee.getLastName().equalsIgnoreCase(lastName) )
				{
					employeeWithParams.add(employee);
				}
			}
		}
		
		return employeeWithParams;
	}
	
	public Employee saveEmployee(Employee newEmployee)
	{
		employeeList.add(newEmployee);
		return newEmployee;
		
	}
	
	public Boolean deleteEmployee(String id)
	{
		for(Employee employee : employeeList)
		{
			if(id.equals(employee.getId()))
			{
				employeeList.remove(employee);
			}
		}
		return true;
	}
	
	public Employee updateEmployee(String id, UpdateEmployeeRequest updateEmployeeRequest)
	{
		for(Employee employee: employeeList )
		{
			if(id.equals(employee.getId()))
			{
				if(updateEmployeeRequest.getFirstName() != null)
				{
					employee.setFirstName(updateEmployeeRequest.getFirstName());
				}
				if(updateEmployeeRequest.getLastName() != null)
				{
					employee.setLastName(updateEmployeeRequest.getLastName());
				}
				return employee;
			}
		}
		return null;
	}
}
