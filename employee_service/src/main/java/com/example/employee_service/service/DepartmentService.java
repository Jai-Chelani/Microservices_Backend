package com.example.employee_service.service;

import com.example.employee_service.entity.Department;
import java.util.List;

public interface DepartmentService {
    Department saveDepartment(Department department);
    List<Department> getAllDepartments();
    Department getDepartmentById(Long id);
    Department updateDepartment(Long id, Department updatedDepartment);
    void deleteDepartment(Long id);

    Department createDepartment(Department department);
}
