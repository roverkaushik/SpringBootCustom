package com.homework.module2.Springboot.service;

import com.homework.module2.Springboot.entity.Department;
import com.homework.module2.Springboot.exception.ResourceNotFoundException;
import com.homework.module2.Springboot.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;


    public List<Department> getAll() {
        return departmentRepository.findAll();
    }


    public Department getById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));
    }


    public Department create(Department request) {
        return departmentRepository.save(request);
    }

    public Department update(Long id, Department request) {
        Department existing = getById(id);
        existing.setTitle(request.getTitle());
        existing.setActive(request.getActive());
        return departmentRepository.save(existing);
    }

    public void delete(Long id) {
        departmentRepository.deleteById(id);
    }
}
