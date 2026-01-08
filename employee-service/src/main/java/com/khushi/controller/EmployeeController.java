package com.khushi.controller;
import com.khushi.dto.DepartmentResponseDTO;
import com.khushi.dto.EmployeeRequestDTO;
import com.khushi.dto.EmployeeResponseDTO;
import com.khushi.dto.EmployeeWithDepartmentResponse;
import com.khushi.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping
    public EmployeeResponseDTO save(@Valid @RequestBody EmployeeRequestDTO request) {
        return employeeService.saveEmployee(request);
    }

    @GetMapping
    public List<EmployeeResponseDTO> list() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/{id}")
    public EmployeeResponseDTO get(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }

    @PutMapping("/{id}")
    public EmployeeResponseDTO update(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequestDTO request
    ) {
        return employeeService.updateEmployee(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
    }

    @GetMapping("/{id}/with-department")
    public EmployeeWithDepartmentResponse getEmployeeWithDept(@PathVariable Long id) {
        return employeeService.getEmployeeWithDepartment(id);
    }


}
