package com.homework.module2.Springboot.exception;

public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException(String departmentNotFound) {
        super(departmentNotFound);
    }
}
