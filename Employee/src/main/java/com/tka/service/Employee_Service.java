package com.tka.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.dao.Employee_Dao;
import com.tka.entity.Employee;

@Service
public class Employee_Service {

    @Autowired
    Employee_Dao dao;

    public String insertData(Employee e) {
        return dao.insertData(e);
    }

    public String deleteData(int id) {
        return dao.deleteData(id);
    }

    public String updateData(Employee e, int id) {
        return dao.updateData(e, id);
    }

    public List<Employee> getAllData() {
        return dao.getAllData();
    }

    public Employee getSingleData(int id) {
        return dao.getSingleRecord(id);
    }
}