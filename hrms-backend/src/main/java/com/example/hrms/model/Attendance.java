
package com.example.hrms.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "attendance")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Attendance {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false)
  @JoinColumn(name = "employee_id")
  private Employee employee;

  private LocalDate date;
  private LocalDateTime checkIn;
  private LocalDateTime checkOut;
  private Double workingHours;

  @Enumerated(EnumType.STRING)
  private AttendanceStatus status;

  private boolean lateEntry;
}


