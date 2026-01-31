import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, BehaviorSubject } from 'rxjs';
import { tap } from 'rxjs/operators';
import { UserResponse, LoginRequest, RegisterRequest } from '../models/user.model';

const API = 'http://localhost:8080/api/auth';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private currentUser$ = new BehaviorSubject<UserResponse | null>(null);

  constructor(private http: HttpClient) {
    const stored = sessionStorage.getItem('user');
    if (stored) {
      this.currentUser$.next(JSON.parse(stored));
    }
  }

  get currentUser(): UserResponse | null {
    return this.currentUser$.value;
  }

  get currentUserObservable() {
    return this.currentUser$.asObservable();
  }

  register(req: RegisterRequest): Observable<UserResponse> {
    return this.http.post<UserResponse>(`${API}/register`, req).pipe(
      tap(u => this.setUser(u))
    );
  }

  login(req: LoginRequest): Observable<UserResponse> {
    return this.http.post<UserResponse>(`${API}/login`, req).pipe(
      tap(u => this.setUser(u))
    );
  }

  logout(): void {
    sessionStorage.removeItem('user');
    this.currentUser$.next(null);
  }

  private setUser(u: UserResponse): void {
    sessionStorage.setItem('user', JSON.stringify(u));
    this.currentUser$.next(u);
  }
}
