package com.example.Employee.management.system.service;

import com.example.Employee.management.system.model.Employee;
import com.example.Employee.management.system.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepo employeeRepo;


    public List<Employee> getAllEmployees() {
        return employeeRepo.findAll();
    }


    public Employee getEmployeeById(Integer id) {
        Optional<Employee> employee = employeeRepo.findById(id);
        return employee.orElse(null);
    }


    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeRepo.save(employee);
    }

    public Employee updateEmployee(Integer id, Employee employeeDetails) {
        Optional<Employee> employeeOptional = employeeRepo.findById(id);
        if (employeeOptional.isPresent()) {
            Employee employee = employeeOptional.get();
            employee.setFirstName(employeeDetails.getFirstName());
            employee.setLastName(employeeDetails.getLastName());
            employee.setEmail(employeeDetails.getEmail());
            employee.setDept(employeeDetails.getDept());
            employee.setSalary(employeeDetails.getSalary());
            return employeeRepo.save(employee);
        }
        return null;
    }

    public boolean deleteEmployee(Integer id) {
        if (employeeRepo.existsById(id)) {
            employeeRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
