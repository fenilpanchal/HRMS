
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { Observable, tap } from 'rxjs';

interface LoginRequest {
  email: string;
  password: string;
}

interface AuthResponse {
  token: string;
}

@Injectable({ providedIn: 'root' })
export class AuthService {

  private apiUrl = 'http://localhost:8080/api/auth';

  constructor(private http: HttpClient,
              private router: Router) { }

  login(body: LoginRequest): Observable<AuthResponse> {
    return this.http.post<AuthResponse>(`${this.apiUrl}/login`, body).pipe(
      tap(res => {
        localStorage.setItem('hrms_token', res.token);
      })
    );
  }

  logout(): void {
    localStorage.removeItem('hrms_token');
    this.router.navigate(['/login']);
  }

  getToken(): string | null {
    return localStorage.getItem('hrms_token');
  }

  isLoggedIn(): boolean {
    return !!this.getToken();
  }
}

