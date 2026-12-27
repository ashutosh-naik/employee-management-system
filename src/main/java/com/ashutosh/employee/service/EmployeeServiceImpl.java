package com.ashutosh.employee.service;

import com.ashutosh.employee.dao.EmployeeDao;
import com.ashutosh.employee.entity.Employee;
import com.ashutosh.employee.util.PasswordUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeDao employeeDao;

    public EmployeeServiceImpl(EmployeeDao employeeDao) {
        this.employeeDao = employeeDao;
    }

    @Override
    @Transactional
    public void registerEmployee(Employee employee, String rawPassword) {
        employee.setPasswordHash(PasswordUtil.hashPassword(rawPassword));
        employeeDao.save(employee);
    }

    @Override
    public Optional<Employee> authenticate(String loginId, String rawPassword) {
        return employeeDao.findByLoginId(loginId)
                .filter(employee -> PasswordUtil.verifyPassword(
                        rawPassword, employee.getPasswordHash()));
    }

    @Override
    public boolean isLoginIdTaken(String loginId) {
        return employeeDao.existsByLoginId(loginId);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeDao.findAll();
    }
}