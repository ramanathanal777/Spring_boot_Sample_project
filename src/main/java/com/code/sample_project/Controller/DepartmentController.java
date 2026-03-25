package com.code.sample_project.Controller;
import com.code.sample_project.entity.Department;
import com.code.sample_project.error.DepartmentNotFoundException;
import com.code.sample_project.service.DepartmentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;


    @RestController
    public class DepartmentController {

        @Autowired
        private DepartmentService departmentService;

        private final Logger LOGGER =
                LoggerFactory.getLogger(DepartmentController.class);

        @PostMapping("/departments")
        public Department saveDepartment(@Valid @RequestBody Department department) {
            LOGGER.info("Inside saveDepartment of DepartmentController");
            return departmentService.saveDepartment(department);
        }

        @GetMapping("/departments")
        public List<Department> fetchDepartmentList() {
            LOGGER.info("Inside fetchDepartmentList of DepartmentController");
            return departmentService.fetchDepartmentList();
        }

        @GetMapping("/departments/{id}")
        public Department fetchDepartmentById(@PathVariable("id") Long departmentId)
                throws DepartmentNotFoundException {
            return departmentService.fetchDepartmentById(departmentId);
        }

        @DeleteMapping("/departments/{id}")
        public String deleteDepartmentById(@PathVariable("id") Long departmentId) {
            departmentService.deleteDepartmentById(departmentId);
            return "Department deleted Successfully!!";
        }

        @PutMapping("/departments/{id}")
        public Department updateDepartment(@PathVariable("id") Long departmentId,
                                           @RequestBody Department department) throws DepartmentNotFoundException {
            return departmentService.updateDepartment(departmentId,department);
        }

        @GetMapping("/departments/name/{name}")
        public Department fetchDepartmentByName(@PathVariable("name") String departmentName) {
            return departmentService.fetchDepartmentByName(departmentName);
        }
    }

