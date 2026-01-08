package com.khushi.service;

import com.khushi.dto.DepartmentRequestDTO;
import com.khushi.dto.DepartmentResponseDTO;
import com.khushi.entity.Department;
import com.khushi.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
    public class DepartmentService {

        @Autowired
        private DepartmentRepository repository;

        public DepartmentResponseDTO saveDepartment(DepartmentRequestDTO dto) {
            Department dept = new Department();
            dept.setDeptName(dto.getDeptName());
            dept.setDeptCode(dto.getDeptCode());

            Department saved = repository.save(dept);

            DepartmentResponseDTO response = new DepartmentResponseDTO();
            response.setDeptId(saved.getDeptId());
            response.setDeptName(saved.getDeptName());
            response.setDeptCode(saved.getDeptCode());

            return response;
        }

        public DepartmentResponseDTO getById(Long id) {
            Department dept = repository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Department not found"));

            DepartmentResponseDTO response = new DepartmentResponseDTO();
            response.setDeptId(dept.getDeptId());
            response.setDeptName(dept.getDeptName());
            response.setDeptCode(dept.getDeptCode());

            return response;
        }

}
