package com.example.employee_management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employee_management.entity.Employee;
import com.example.employee_management.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    public Employee saveEmployee(Employee employee){
        return repository.save(employee);
    }

    public List<Employee> getAllEmployees(){
        return repository.findAll();
    }

    public Employee getEmployeeById(Long id){
        return repository.findById(id).orElse(null);
    }

    public Employee updateEmployee(Long id, Employee employee){

        Optional<Employee> optional = repository.findById(id);

        if(optional.isPresent()){

            Employee emp = optional.get();

            emp.setName(employee.getName());
            emp.setDepartment(employee.getDepartment());
            emp.setSalary(employee.getSalary());

            return repository.save(emp);
        }

        return null;
    }

    public void deleteEmployee(Long id){
        repository.deleteById(id);
    }

}



