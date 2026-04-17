package com.homework.module2.Springboot.controller;

import com.homework.module2.Springboot.entity.Department;
import com.homework.module2.Springboot.service.DepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @GetMapping
    public List<Department> getAll(){
        return departmentService.getAll();
    }

    @GetMapping("/{id}")
    public Department getById(@PathVariable Long id){
        return departmentService.getById(id);
    }

    @PostMapping
    public Department create(@Valid @RequestBody Department request){
        return departmentService.create(request);
    }

    @PutMapping("/{id}")
    public  Department update(@PathVariable Long id, @Valid @RequestBody Department request){
        return departmentService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        departmentService.delete(id);
    }



}
