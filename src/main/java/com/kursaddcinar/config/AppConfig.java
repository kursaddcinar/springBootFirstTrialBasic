package com.kursaddcinar.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.kursaddcinar.model.Employee;

@Configuration
public class AppConfig {
	
	@Bean
	public List<Employee> employeeList(){
		
		List<Employee> employeeList = new ArrayList<>();
		employeeList.add(new Employee("1","kursat","cinar"));
		employeeList.add(new Employee("2","harun","kara"));
		employeeList.add(new Employee("3","gurkan","oruc"));
		employeeList.add(new Employee("4","ilhan","ekber"));
		employeeList.add(new Employee("5","faruk","candan"));
		
		return employeeList;
	}
}
