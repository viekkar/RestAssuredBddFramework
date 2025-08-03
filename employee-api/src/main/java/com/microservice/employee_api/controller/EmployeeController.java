package com.microservice.employee_api.controller;

import com.microservice.employee_api.model.Employee;
import com.microservice.employee_api.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return service.getAll();
    }


    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable int id) {
        Employee emp = service.getById(id);
        if (emp != null) {
            return ResponseEntity.ok(emp);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
        Employee saved = service.save(employee);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable int id, @RequestBody Employee updatedEmployee) {
        Employee updated = service.update(id, updatedEmployee);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable int id) {
        if (service.delete(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/runquery")
    public ResponseEntity<Object> runQuery(@RequestBody String sql) {
        try {
            // Check if it is a SELECT query
            if (sql.trim().toLowerCase().startsWith("select")) {
                List<Map<String, Object>> resultList = jdbcTemplate.queryForList(sql);
                return ResponseEntity.ok(resultList); // Returns JSON array
            } else {
                jdbcTemplate.execute(sql);
                return ResponseEntity.ok("✅ Query executed successfully");
            }
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("❌ Error: " + e.getMessage());
        }
    }



    @PostMapping("/getemployees")
    public List<Employee> getAllEmployeesForQuery(@RequestBody String sql) {
        return service.getAll();
    }
}