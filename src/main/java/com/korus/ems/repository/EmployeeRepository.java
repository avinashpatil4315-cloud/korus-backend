package com.korus.ems.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.korus.ems.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}