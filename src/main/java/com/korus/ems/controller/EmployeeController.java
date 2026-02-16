package com.korus.ems.controller;

import com.korus.ems.dto.EmployeeDTO;
import com.korus.ems.model.Employee;
import com.korus.ems.repository.EmployeeRepository;
import com.korus.ems.response.ApiResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin
public class EmployeeController {

    @Autowired
    private EmployeeRepository repo;

    // 🔥 6 Digit Unique ID Generator
    private Long generateEmpId() {
        Long id;
        do {
            id = 100000L + (long)(Math.random() * 900000);
        } while (repo.existsById(id));
        return id;
    }

    // 🔄 DTO ➜ Entity
    private Employee convertToEntity(EmployeeDTO dto) {
        Employee emp = new Employee();
        emp.setEmpID(dto.getEmpID());
        emp.setName(dto.getName());
        emp.setLname(dto.getLname());
        emp.setDob(dto.getDob());
        emp.setSalary(dto.getSalary());
        emp.setAddress(dto.getAddress());
        emp.setAadhar(dto.getAadhar());
        emp.setPhone(dto.getPhone());
        emp.setEmail(dto.getEmail());
        emp.setEducation(dto.getEducation());
        emp.setDesignation(dto.getDesignation());
        return emp;
    }

    // 🔄 Entity ➜ DTO
    private EmployeeDTO convertToDTO(Employee emp) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setEmpID(emp.getEmpID());
        dto.setName(emp.getName());
        dto.setLname(emp.getLname());
        dto.setDob(emp.getDob());
        dto.setSalary(emp.getSalary());
        dto.setAddress(emp.getAddress());
        dto.setAadhar(emp.getAadhar());
        dto.setPhone(emp.getPhone());
        dto.setEmail(emp.getEmail());
        dto.setEducation(emp.getEducation());
        dto.setDesignation(emp.getDesignation());
        return dto;
    }

    // ✅ GET ALL
    @GetMapping
    public ApiResponse<List<EmployeeDTO>> getAll(){

        List<EmployeeDTO> list = repo.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();

        return new ApiResponse<>(
                true,
                "Employees fetched successfully",
                list
        );
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public ApiResponse<EmployeeDTO> getById(@PathVariable Long id){

        Employee emp = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        return new ApiResponse<>(
                true,
                "Employee fetched successfully",
                convertToDTO(emp)
        );
    }

    // ✅ POST
    @PostMapping
    public ApiResponse<EmployeeDTO> add(@Valid @RequestBody EmployeeDTO dto){

        Employee emp = convertToEntity(dto);
        emp.setEmpID(generateEmpId());

        Employee saved = repo.save(emp);

        return new ApiResponse<>(
                true,
                "Employee created successfully",
                convertToDTO(saved)
        );
    }

    // ✅ PUT
    @PutMapping("/{id}")
    public ApiResponse<EmployeeDTO> update(@PathVariable Long id,
                                           @Valid @RequestBody EmployeeDTO updatedDto){

        Employee emp = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        emp.setName(updatedDto.getName());
        emp.setLname(updatedDto.getLname());
        emp.setDob(updatedDto.getDob());
        emp.setSalary(updatedDto.getSalary());
        emp.setAddress(updatedDto.getAddress());
        emp.setAadhar(updatedDto.getAadhar());
        emp.setPhone(updatedDto.getPhone());
        emp.setEmail(updatedDto.getEmail());
        emp.setEducation(updatedDto.getEducation());
        emp.setDesignation(updatedDto.getDesignation());

        Employee saved = repo.save(emp);

        return new ApiResponse<>(
                true,
                "Employee updated successfully",
                convertToDTO(saved)
        );
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(@PathVariable Long id){

        Employee emp = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        repo.delete(emp);

        return new ApiResponse<>(
                true,
                "Employee deleted successfully with id: " + id,
                null
        );
    }
}