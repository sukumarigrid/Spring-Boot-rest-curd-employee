package com.surbhi.springboot.curddemo.service;

import com.surbhi.springboot.curddemo.entity.Employee;
import org.springframework.stereotype.Component;

import java.util.List;

public interface EmployeeService {

    List<Employee> findAll();
    Employee findById(int theId);
    Employee save(Employee theEmployee);
    void deleteById(int theId);
}
