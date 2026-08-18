package com.example.EmployeeProject.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.EmployeeProject.entity.Employee;
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, String>{
             Optional<Employee> findById(int id);
             Optional<Employee> deleteById(int id);
}
