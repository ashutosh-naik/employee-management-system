package com.ashutosh.employee.dao;

import com.ashutosh.employee.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeDaoImpl implements EmployeeDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void save(Employee employee) {
        entityManager.persist(employee);
    }

    @Override
    public Optional<Employee> findByLoginId(String loginId) {

        String jpql = "SELECT e FROM Employee e " + "WHERE e.loginId = :loginId";

        Employee employee = entityManager.createQuery(jpql, Employee.class).setParameter("loginId", loginId).getSingleResultOrNull();

        return Optional.ofNullable(employee);
    }

    @Override
    public boolean existsByLoginId(String loginId) {

        String jpql = "SELECT COUNT(e) FROM Employee e " + "WHERE e.loginId = :loginId";

        Long count = entityManager.createQuery(jpql, Long.class).setParameter("loginId", loginId).getSingleResult();

        return count > 0;
    }

    @Override
    public List<Employee> findAll() {

        String jpql = "SELECT e FROM Employee e " + "ORDER BY e.id DESC";

        return entityManager.createQuery(jpql, Employee.class).getResultList();
    }

    @Override
    public List<Employee> findAllExcept(Long id) {
        String jpql = "SELECT e FROM Employee e WHERE e.id <> :id ORDER BY e.id DESC";
        return entityManager.createQuery(jpql, Employee.class)
                .setParameter("id", id)
                .getResultList();
    }
}