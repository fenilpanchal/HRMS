
package com.example.hrms.controller;

import com.example.hrms.model.Payroll;
import com.example.hrms.repository.EmployeeRepository;
import com.example.hrms.repository.PayrollRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/payroll")
@CrossOrigin(origins = "${app.cors.allowed-origins}")
public class PayrollController {

  private final PayrollRepository payrollRepository;
  private final EmployeeRepository employeeRepository;

  public PayrollController(PayrollRepository payrollRepository,
                           EmployeeRepository employeeRepository) {
    this.payrollRepository = payrollRepository;
    this.employeeRepository = employeeRepository;
  }

  @PostMapping("/generate/{employeeId}/{year}/{month}")
  @PreAuthorize("hasAnyRole('ADMIN','HR')")
  public ResponseEntity<Payroll> generate(@PathVariable Long employeeId,
                                          @PathVariable int year,
                                          @PathVariable int month) {
    return employeeRepository.findById(employeeId)
        .map(emp -> {
          // Simplified salary calculation (replace with real logic)
          Payroll p = Payroll.builder()
              .employee(emp)
              .year(year)
              .month(month)
              .basicSalary(30000.0)
              .hra(10000.0)
              .allowances(5000.0)
              .pfDeduction(3000.0)
              .taxDeduction(4000.0)
              .netSalary(30000.0 + 10000.0 + 5000.0 - 3000.0 - 4000.0)
              .generatedAt(LocalDateTime.now())
              .build();
          return ResponseEntity.ok(payrollRepository.save(p));
        })
        .orElse(ResponseEntity.notFound().build());
  }

  @GetMapping("/employee/{employeeId}")
  @PreAuthorize("hasAnyRole('ADMIN','HR','EMPLOYEE')")
  public List<Payroll> history(@PathVariable Long employeeId) {
    return payrollRepository.findByEmployeeId(employeeId);
  }
}


