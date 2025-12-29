package com.example.departmentcrud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.departmentcrud.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
