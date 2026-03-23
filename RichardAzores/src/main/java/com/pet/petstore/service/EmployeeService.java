package com.pet.petstore.service;

import com.pet.petstore.model.Employee;

import java.util.List;

public interface EmployeeService {
    List<Employee> getEmployee();
    Employee saveEmployee(Employee employee);
}
