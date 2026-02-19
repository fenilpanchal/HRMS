

import { Component } from '@angular/core';
import { FormBuilder, FormGroup } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html'
})
export class LoginComponent {

  form: FormGroup;
  error: string | null = null;

  constructor(private fb: FormBuilder,
              private authService: AuthService,
              private router: Router) {
    this.form = this.fb.group({
      email: ['admin@hrms.com'],
      password: ['admin123']
    });
  }

  onSubmit(): void {
    this.error = null;
    this.authService.login(this.form.value).subscribe({
      next: () => this.router.navigate(['/']),
      error: () => this.error = 'Invalid credentials'
    });
  }
}


