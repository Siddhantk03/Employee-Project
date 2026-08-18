package com.example.EmployeeProject.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.example.EmployeeProject.entity.Employee;
import com.example.EmployeeProject.exception.EmployeeNotFoundException;
import com.example.EmployeeProject.repository.EmployeeRepository;
import jakarta.transaction.Transactional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public String createEmployee(Employee employee) {
        employeeRepository.save(employee);
        return "Data inserted";
    }

    public List<Employee> fetchAllEmployee() {
        return employeeRepository.findAll();
    }

    public Employee fetchEmployeeById(int id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));
    }

    public String updateEmployee(int id, Employee employee) {
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));

        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setName(employee.getName());
        existingEmployee.setSalary(employee.getSalary());
        existingEmployee.setDepartment(employee.getDepartment());
        employeeRepository.save(existingEmployee);

        return "Employee updated successfully";
    }

    @Transactional
    public String deleteEmployee(int id) {
        Optional<Employee> employeeOptional = employeeRepository.findById(id);
        if (employeeOptional.isEmpty()) {
            throw new EmployeeNotFoundException("Employee not found with id: " + id);
        }
        employeeRepository.deleteById(id);
        return "Employee deleted successfully";
    }
}