
package com.example.hrms.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "leave_requests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeaveRequest {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false)
  @JoinColumn(name = "employee_id")
  private Employee employee;

  @Enumerated(EnumType.STRING)
  private LeaveType type;

  @Enumerated(EnumType.STRING)
  private LeaveStatus status = LeaveStatus.PENDING;

  private LocalDate startDate;
  private LocalDate endDate;
  private String reason;

  @ManyToOne
  @JoinColumn(name = "approved_by")
  private User approvedBy;

  private LocalDateTime approvedAt;
}


