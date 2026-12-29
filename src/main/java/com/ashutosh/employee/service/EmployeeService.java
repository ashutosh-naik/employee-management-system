package com.ashutosh.employee.service;

import com.ashutosh.employee.entity.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {

    void registerEmployee(Employee employee, String rawPassword);

    Optional<Employee> authenticate(String loginId, String rawPassword);

    boolean isLoginIdTaken(String loginId);

    List<Employee> getOtherEmployees(Long loggedInId);
}