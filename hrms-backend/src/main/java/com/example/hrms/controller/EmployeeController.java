
package com.example.hrms.controller;

import com.example.hrms.model.Employee;
import com.example.hrms.repository.EmployeeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "${app.cors.allowed-origins}")
public class EmployeeController {

  private final EmployeeRepository employeeRepository;

  public EmployeeController(EmployeeRepository employeeRepository) {
    this.employeeRepository = employeeRepository;
  }

  @GetMapping
  @PreAuthorize("hasAnyRole('ADMIN','HR')")
  public List<Employee> getAll() {
    return employeeRepository.findByActiveTrue();
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('ADMIN','HR','EMPLOYEE')")
  public ResponseEntity<Employee> getById(@PathVariable Long id) {
    return employeeRepository.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @PreAuthorize("hasAnyRole('ADMIN','HR')")
  public Employee create(@RequestBody Employee employee) {
    employee.setId(null);
    return employeeRepository.save(employee);
  }

  @PutMapping("/{id}")
  @PreAuthorize("hasAnyRole('ADMIN','HR')")
  public ResponseEntity<Employee> update(@PathVariable Long id,
                                         @RequestBody Employee updated) {
    return employeeRepository.findById(id)
        .map(e -> {
          updated.setId(e.getId());
          return ResponseEntity.ok(employeeRepository.save(updated));
        })
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping("/{id}/deactivate")
  @PreAuthorize("hasAnyRole('ADMIN','HR')")
  public ResponseEntity<?> deactivate(@PathVariable Long id) {
    return employeeRepository.findById(id)
        .map(e -> {
          e.setActive(false);
          employeeRepository.save(e);
          return ResponseEntity.ok().build();
        })
        .orElse(ResponseEntity.notFound().build());
  }
}


