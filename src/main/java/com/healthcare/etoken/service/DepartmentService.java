package com.healthcare.etoken.service;

import com.healthcare.etoken.dto.DepartmentDTO;
import com.healthcare.etoken.model.Department;
import com.healthcare.etoken.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public List<DepartmentDTO> getAllActiveDepartments() {
        return departmentRepository.findByActiveTrue()
                .stream()
                .map(DepartmentDTO::new)
                .toList();
    }

    public List<DepartmentDTO> getAllDepartments() {
        return departmentRepository.findAll()
                .stream()
                .map(DepartmentDTO::new)
                .toList();
    }

    public DepartmentDTO getDepartmentById(Long id) {
        Department dept = departmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Department not found with id: " + id));
        return new DepartmentDTO(dept);
    }

    public DepartmentDTO createDepartment(DepartmentDTO dto) {
        if (departmentRepository.findByCode(dto.getCode()).isPresent()) {
            throw new IllegalArgumentException("Department code already exists: " + dto.getCode());
        }
        Department dept = new Department(dto.getName(), dto.getCode().toUpperCase(), dto.getDescription(), dto.getIconClass());
        dept.setActive(dto.isActive());
        return new DepartmentDTO(departmentRepository.save(dept));
    }

    public DepartmentDTO updateDepartment(Long id, DepartmentDTO dto) {
        Department dept = departmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Department not found with id: " + id));

        dept.setName(dto.getName());
        dept.setDescription(dto.getDescription());
        if (dto.getIconClass() != null) {
            dept.setIconClass(dto.getIconClass());
        }
        dept.setActive(dto.isActive());

        return new DepartmentDTO(departmentRepository.save(dept));
    }

    public void deleteDepartment(Long id) {
        Department dept = departmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Department not found with id: " + id));
        dept.setActive(false);
        departmentRepository.save(dept);
    }
}
