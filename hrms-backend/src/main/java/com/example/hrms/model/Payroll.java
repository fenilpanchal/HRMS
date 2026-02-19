
package com.example.hrms.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "payroll")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payroll {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false)
  @JoinColumn(name = "employee_id")
  private Employee employee;

  private int year;
  private int month;

  private Double basicSalary;
  private Double hra;
  private Double allowances;
  private Double pfDeduction;
  private Double taxDeduction;
  private Double netSalary;

  private LocalDateTime generatedAt;
}


