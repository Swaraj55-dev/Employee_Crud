package com.tka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.tka.entity.Employee;
import com.tka.service.Employee_Service;

@RestController
@RequestMapping("/employee")
public class Employee_Controller {

    @Autowired
    Employee_Service service;

    @PostMapping("/add")
    public String insertData(@RequestBody Employee e) {
        return service.insertData(e);
    }

    @DeleteMapping("/remove/{id}")
    public String deleteData(@PathVariable int id) {
        return service.deleteData(id);
    }

    @PutMapping("/update/{id}")
    public String updateData(@RequestBody Employee e, @PathVariable int id) {
        return service.updateData(e, id);
    }

    @GetMapping("/fetchAll")
    public List<Employee> getAllData() {
        return service.getAllData();
    }

    @GetMapping("/single")
    public Employee getSingleData(@RequestParam int id) {
        return service.getSingleData(id);
    }
}