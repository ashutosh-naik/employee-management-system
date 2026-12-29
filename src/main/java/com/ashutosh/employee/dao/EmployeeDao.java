package com.ashutosh.employee.dao;

import com.ashutosh.employee.entity.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeDao {

    void save(Employee employee);

    Optional<Employee> findByLoginId(String loginId);

    boolean existsByLoginId(String loginId);

    List<Employee> findAll();

    List<Employee> findAllExcept(Long id);
}