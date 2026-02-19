
package com.example.hrms.controller;

import com.example.hrms.model.*;
import com.example.hrms.repository.AttendanceRepository;
import com.example.hrms.repository.EmployeeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.*;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin(origins = "${app.cors.allowed-origins}")
public class AttendanceController {

  private final AttendanceRepository attendanceRepository;
  private final EmployeeRepository employeeRepository;

  public AttendanceController(AttendanceRepository attendanceRepository,
                              EmployeeRepository employeeRepository) {
    this.attendanceRepository = attendanceRepository;
    this.employeeRepository = employeeRepository;
  }

  @PostMapping("/check-in/{employeeId}")
  @PreAuthorize("hasRole('EMPLOYEE')")
  public ResponseEntity<Attendance> checkIn(@PathVariable Long employeeId) {
    Employee emp = employeeRepository.findById(employeeId).orElseThrow();
    LocalDate today = LocalDate.now();

    Attendance attendance = Attendance.builder()
        .employee(emp)
        .date(today)
        .checkIn(LocalDateTime.now())
        .status(AttendanceStatus.PRESENT)
        .lateEntry(LocalTime.now().isAfter(LocalTime.of(9, 30)))
        .build();

    return ResponseEntity.ok(attendanceRepository.save(attendance));
  }

  @PostMapping("/check-out/{attendanceId}")
  @PreAuthorize("hasRole('EMPLOYEE')")
  public ResponseEntity<Attendance> checkOut(@PathVariable Long attendanceId) {
    return attendanceRepository.findById(attendanceId)
        .map(a -> {
          a.setCheckOut(LocalDateTime.now());
          if (a.getCheckIn() != null && a.getCheckOut() != null) {
            Duration d = Duration.between(a.getCheckIn(), a.getCheckOut());
            a.setWorkingHours(d.toMinutes() / 60.0);
          }
          return ResponseEntity.ok(attendanceRepository.save(a));
        })
        .orElse(ResponseEntity.notFound().build());
  }

  @GetMapping("/monthly/{employeeId}/{year}/{month}")
  @PreAuthorize("hasAnyRole('ADMIN','HR','EMPLOYEE')")
  public List<Attendance> monthly(@PathVariable Long employeeId,
                                  @PathVariable int year,
                                  @PathVariable int month) {
    LocalDate from = LocalDate.of(year, month, 1);
    LocalDate to = from.withDayOfMonth(from.lengthOfMonth());
    return attendanceRepository.findByEmployeeIdAndDateBetween(employeeId, from, to);
  }
}


