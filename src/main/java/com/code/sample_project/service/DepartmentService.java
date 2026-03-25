package com.code.sample_project.service;

import com.code.sample_project.entity.Department;
import com.code.sample_project.error.DepartmentNotFoundException;

import java.util.List;

public interface DepartmentService {

    Department saveDepartment(Department department);

    List<Department> fetchDepartmentList();

    Department fetchDepartmentById(Long departmentId) throws DepartmentNotFoundException;

    void deleteDepartmentById(Long departmentId);

    Department updateDepartment(Long departmentId, Department department) throws DepartmentNotFoundException;

    Department fetchDepartmentByName(String departmentName);
}