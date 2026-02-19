
package com.example.hrms.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "employees")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(unique = true, nullable = false)
  private String employeeCode;

  private String firstName;
  private String lastName;
  private String email;
  private String phone;
  private LocalDate dateOfJoining;
  private boolean active = true;

  @ManyToOne
  @JoinColumn(name = "department_id")
  private Department department;

  @ManyToOne
  @JoinColumn(name = "designation_id")
  private Designation designation;

  @OneToOne
  @JoinColumn(name = "user_id")
  private User user;
}


