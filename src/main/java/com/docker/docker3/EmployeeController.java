package com.docker.docker3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.GetExchange;

@RestController
public class EmployeeController {
    
    EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @GetExchange("/employee/{name}")
    public Employee saveEmployee(@PathVariable String name){

        Employee employee = employeeRepository.save(new Employee(name));
        return employee;
    }
}
