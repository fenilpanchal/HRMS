
import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';

interface Employee {
  id: number;
  employeeCode: string;
  firstName: string;
  lastName: string;
  email: string;
  active: boolean;
}

@Component({
  selector: 'app-employee-list',
  templateUrl: './employee-list.component.html'
})
export class EmployeeListComponent implements OnInit {

  employees: Employee[] = [];

  constructor(private http: HttpClient) { }

  ngOnInit(): void {
    this.http.get<Employee[]>('http://localhost:8080/api/employees')
      .subscribe(data => this.employees = data);
  }
}

