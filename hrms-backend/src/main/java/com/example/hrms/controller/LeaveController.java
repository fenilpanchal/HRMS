
package com.example.hrms.controller;

import com.example.hrms.model.LeaveRequest;
import com.example.hrms.model.LeaveStatus;
import com.example.hrms.repository.LeaveRequestRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
@CrossOrigin(origins = "${app.cors.allowed-origins}")
public class LeaveController {

  private final LeaveRequestRepository leaveRequestRepository;

  public LeaveController(LeaveRequestRepository leaveRequestRepository) {
    this.leaveRequestRepository = leaveRequestRepository;
  }

  @PostMapping
  @PreAuthorize("hasRole('EMPLOYEE')")
  public LeaveRequest apply(@RequestBody LeaveRequest request) {
    request.setId(null);
    request.setStatus(LeaveStatus.PENDING);
    return leaveRequestRepository.save(request);
  }

  @GetMapping("/employee/{employeeId}")
  @PreAuthorize("hasAnyRole('ADMIN','HR','EMPLOYEE')")
  public List<LeaveRequest> byEmployee(@PathVariable Long employeeId) {
    return leaveRequestRepository.findByEmployeeId(employeeId);
  }

  @PostMapping("/{id}/approve")
  @PreAuthorize("hasAnyRole('ADMIN','HR')")
  public ResponseEntity<LeaveRequest> approve(@PathVariable Long id) {
    return updateStatus(id, LeaveStatus.APPROVED);
  }

  @PostMapping("/{id}/reject")
  @PreAuthorize("hasAnyRole('ADMIN','HR')")
  public ResponseEntity<LeaveRequest> reject(@PathVariable Long id) {
    return updateStatus(id, LeaveStatus.REJECTED);
  }

  private ResponseEntity<LeaveRequest> updateStatus(Long id, LeaveStatus status) {
    return leaveRequestRepository.findById(id)
        .map(lr -> {
          lr.setStatus(status);
          return ResponseEntity.ok(leaveRequestRepository.save(lr));
        })
        .orElse(ResponseEntity.notFound().build());
  }
}


