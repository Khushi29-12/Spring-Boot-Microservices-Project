package com.khushi.controller;


import com.khushi.dto.DepartmentRequestDTO;
import com.khushi.dto.DepartmentResponseDTO;
import com.khushi.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
    @RequestMapping("/api/departments")
    public class DepartmentController {

        @Autowired
        private DepartmentService service;

        @PostMapping
        public ResponseEntity<DepartmentResponseDTO> create(
                @RequestBody DepartmentRequestDTO dto) {
            return new ResponseEntity<>(service.saveDepartment(dto), HttpStatus.CREATED);
        }

        @GetMapping("/{id}")
        public ResponseEntity<DepartmentResponseDTO> getById(@PathVariable Long id) {
            return ResponseEntity.ok(service.getById(id));
        }
    }


