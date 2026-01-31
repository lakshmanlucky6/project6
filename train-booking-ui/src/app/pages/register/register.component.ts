import { Component } from '@angular/core';
import { Router, RouterLink } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../services/auth.service';
import { RegisterRequest } from '../../models/user.model';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [FormsModule, RouterLink],
  templateUrl: './register.component.html',
  styleUrl: './register.component.css'
})
export class RegisterComponent {
  req: RegisterRequest = {
    firstName: '',
    lastName: '',
    email: '',
    password: '',
    mobileNumber: '',
    gender: '',
    dateOfBirth: '',
    role: 'CUSTOMER'
  };
  error = '';

  constructor(private auth: AuthService, private router: Router) {}

  onSubmit(): void {
    this.error = '';
    this.auth.register(this.req).subscribe({
      next: () => this.router.navigate(['/search']),
      error: (err) => this.error = err.error?.message || err.message || 'Registration failed'
    });
  }
}
