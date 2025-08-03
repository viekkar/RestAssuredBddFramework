package com.microservice.employee_api.service;

import com.microservice.employee_api.model.Employee;
import com.microservice.employee_api.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public List<Employee> getAll() {
        return repo.findAll();
    }

    public Employee getById(int id) {
        return repo.findById(id).orElse(null);
    }



    public Employee save(Employee emp) {
        return repo.save(emp);
    }

    public Employee update(Integer id, Employee newEmp) {
        return repo.findById(id).map(e -> {
            e.setFirstName(newEmp.getFirstName());
            e.setLastName(newEmp.getLastName());
            e.setEmail(newEmp.getEmail());
            e.setDepartment(newEmp.getDepartment());
            e.setSalary(newEmp.getSalary());
            return repo.save(e);
        }).orElse(null);
    }
    public boolean delete(int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
