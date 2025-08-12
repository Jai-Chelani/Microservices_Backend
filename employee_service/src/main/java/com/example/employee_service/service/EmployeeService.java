package com.example.employee_service.service;

import com.example.employee_service.entity.Employee;
import java.util.List;

public interface EmployeeService {
    Employee saveEmployee(Employee employee);
    List<Employee> getAllEmployees();
    Employee getEmployeeById(Long id);
    List<Employee> getEmployeesByDepartmentId(Long departmentId);
    Employee updateEmployee(Long id, Employee updatedEmployee);
    void deleteEmployee(Long id);

    Employee createEmployee(Employee employee);
}
