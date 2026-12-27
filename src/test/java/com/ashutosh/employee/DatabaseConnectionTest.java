package com.ashutosh.employee;

import com.ashutosh.employee.config.DatabaseConfig;
import com.ashutosh.employee.dao.EmployeeDao;
import com.ashutosh.employee.entity.Employee;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;
import java.util.Optional;

public class DatabaseConnectionTest {

    public static void main(String[] args) {

        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(
                             DatabaseConfig.class)) {

            System.out.println("Spring configuration loaded successfully.");

            EmployeeDao employeeDao = context.getBean(EmployeeDao.class);

            System.out.println("EmployeeDao loaded successfully.");

            List<Employee> employees = employeeDao.findAll();

            System.out.println("Total employees: " + employees.size());

            boolean exists = employeeDao.existsByLoginId("ashutosh");

            System.out.println("Login ID exists: " + exists);

            Optional<Employee> employee =
                    employeeDao.findByLoginId("ashutosh");

            if (employee.isPresent()) {
                System.out.println("Employee found: "
                        + employee.get().getName());
            } else {
                System.out.println("Employee not found.");
            }

            System.out.println("DAO read operations completed.");
        }
    }
}