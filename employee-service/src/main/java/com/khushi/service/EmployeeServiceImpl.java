package com.khushi.service;

import com.khushi.dto.EmployeeRequestDTO;
import com.khushi.dto.EmployeeResponseDTO;
import com.khushi.dto.EmployeeWithDepartmentResponse;
import com.khushi.dto.DepartmentResponseDTO;
import com.khushi.entity.Employee;
import com.khushi.feign.DepartmentClient;
import com.khushi.mapper.EmployeeMapper;
import com.khushi.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentClient departmentClient;

    // ----------------- CRUD Operations -----------------

    @Override
    public EmployeeResponseDTO saveEmployee(EmployeeRequestDTO request) {
        Employee employee = EmployeeMapper.toEntity(request);
        Employee saved = employeeRepository.save(employee);
        return EmployeeMapper.toResponseDTO(saved);
    }

    @Override
    public List<EmployeeResponseDTO> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(EmployeeMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeResponseDTO getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        return EmployeeMapper.toResponseDTO(employee);
    }

    @Override
    public EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO request) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        // Update fields
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setEmail(request.getEmail());
        employee.setPhone(request.getPhone());
        employee.setDepartmentId(request.getDepartmentId());
        employee.setRole(request.getRole());
        employee.setSalary(request.getSalary());

        Employee updated = employeeRepository.save(employee);
        return EmployeeMapper.toResponseDTO(updated);
    }

    @Override
    public void deleteEmployee(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        employeeRepository.delete(employee);
    }

    // ----------------- Employee with Department -----------------

    @Override
    public EmployeeWithDepartmentResponse getEmployeeWithDepartment(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        EmployeeWithDepartmentResponse response = new EmployeeWithDepartmentResponse();
        response.setEmpId(employee.getEmpId());
        response.setFullName(employee.getFirstName() + " " + employee.getLastName());
        response.setEmail(employee.getEmail());
        response.setPhone(employee.getPhone());
        response.setDepartmentId(employee.getDepartmentId());
        response.setRole(employee.getRole());
        response.setSalary(employee.getSalary());
        response.setHireDate(employee.getHireDate());

        // ---------------- Safe Feign call ----------------
        try {
            if (employee.getDepartmentId() != null && employee.getDepartmentId() > 0) {
                DepartmentResponseDTO department = departmentClient.getDepartment(employee.getDepartmentId());
                response.setDepartmentName(department.getDeptName()); // match your DTO field
                response.setDepartmentCode(department.getDeptCode()); // match your DTO field
            } else {
                response.setDepartmentName("N/A");
                response.setDepartmentCode("N/A");
            }
        } catch (Exception e) {
            // Log the error but prevent 404 from breaking the response
            System.out.println("Feign error: " + e.getMessage());
            response.setDepartmentName("N/A");
            response.setDepartmentCode("N/A");
        }

        return response;
    }
}
