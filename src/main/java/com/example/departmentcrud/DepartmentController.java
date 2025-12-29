package com.example.departmentcrud.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.departmentcrud.Department;
import com.example.departmentcrud.repository.DepartmentRepository;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentRepository repository;

    public DepartmentController(DepartmentRepository repository) {
        this.repository = repository;
    }

    // CREATE
    @PostMapping
    public Department createDepartment(@RequestBody Department department) {
        return repository.save(department);
    }

    // READ ALL
    @GetMapping
    public List<Department> getAllDepartments() {
        return repository.findAll();
    }

    // UPDATE
    @PutMapping("/{id}")
    public Department updateDepartment(
            @PathVariable Long id,
            @RequestBody Department updatedDepartment) {

        Department dept = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        dept.setName(updatedDepartment.getName());
        dept.setDescription(updatedDepartment.getDescription());

        return repository.save(dept);
    }
}
