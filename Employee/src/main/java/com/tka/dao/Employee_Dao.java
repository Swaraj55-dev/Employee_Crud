package com.tka.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tka.entity.Employee;

@Repository
public class Employee_Dao {

    @Autowired
    SessionFactory factory;

    public String insertData(Employee e) {
        Session session = factory.openSession();
        Transaction tr = session.beginTransaction();

        session.persist(e);

        tr.commit();
        session.close();

        return "Employee inserted";
    }

    public String deleteData(int id) {
        Session session = factory.openSession();
        Transaction tr = session.beginTransaction();

        Employee emp = session.get(Employee.class, id);
        if (emp != null) {
            session.remove(emp);
        }

        tr.commit();
        session.close();

        return "Employee deleted";
    }

    public String updateData(Employee e, int id) {
        Session session = factory.openSession();
        Transaction tr = session.beginTransaction();

        Employee emp = session.get(Employee.class, id);

        if (emp != null) {
            emp.setFirstName(e.getFirstName());
            emp.setLastName(e.getLastName());
            emp.setEmail(e.getEmail());
            emp.setPhone(e.getPhone());
            emp.setDepartment(e.getDepartment());
            emp.setDesignation(e.getDesignation());
            emp.setSalary(e.getSalary());
            emp.setAddress(e.getAddress());
            emp.setCity(e.getCity());
            emp.setJoinDate(e.getJoinDate());
            emp.setActive(e.getActive());

            session.merge(emp);
        }

        tr.commit();
        session.close();

        return "Employee updated";
    }

    public List<Employee> getAllData() {
        Session session = factory.openSession();
        Transaction tr = session.beginTransaction();

        Query<Employee> query = session.createQuery("from Employee", Employee.class);
        List<Employee> list = query.getResultList();

        tr.commit();
        session.close();

        return list;
    }

    public Employee getSingleRecord(int id) {
        Session session = factory.openSession();
        Transaction tr = session.beginTransaction();

        Query<Employee> query = session.createQuery("from Employee where empId = :id", Employee.class);
        query.setParameter("id", id);

        Employee emp = query.getSingleResult();

        tr.commit();
        session.close();

        return emp;
    }
}