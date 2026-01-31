import { Component, OnInit } from '@angular/core';
import { Router, RouterLink } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../services/auth.service';
import { BookingService } from '../../services/booking.service';
import { Booking, BookingRequest } from '../../models/booking.model';

interface BookingContext {
  scheduleId: number;
  train: { trainId: number; trainName: string; trainNumber: string; priceAC1?: number; priceAC2?: number; priceSleeper?: number; priceGeneral?: number };
  travelDate: string;
  coachType: string;
}

@Component({
  selector: 'app-booking',
  standalone: true,
  imports: [FormsModule, RouterLink],
  templateUrl: './booking.component.html',
  styleUrl: './booking.component.css'
})
export class BookingComponent implements OnInit {
  context: BookingContext | null = null;
  passengerCount = 1;
  passengers: { name: string; age: number; gender: string }[] = [{ name: '', age: 0, gender: 'MALE' }];
  loading = false;
  error = '';
  success = false;
  confirmedBooking: any = null;

  constructor(
    public auth: AuthService,
    private bookingService: BookingService,
    private router: Router
  ) {}

  ngOnInit(): void {
    const stored = sessionStorage.getItem('bookingContext');
    if (!stored) {
      this.router.navigate(['/search']);
      return;
    }
    this.context = JSON.parse(stored);
  }

  get pricePerSeat(): number {
    if (!this.context?.train) return 0;
    const t = this.context.train;
    switch (this.context.coachType) {
      case 'FIRST_AC': return t.priceAC1 ?? 0;
      case 'SECOND_AC': return t.priceAC2 ?? 0;
      case 'SLEEPER': return t.priceSleeper ?? 0;
      case 'GENERAL': return t.priceGeneral ?? 0;
      default: return 0;
    }
  }

  get totalCost(): number {
    return this.pricePerSeat * this.passengers.length;
  }

  updatePassengerCount(): void {
    const n = Math.min(10, Math.max(1, this.passengerCount));
    this.passengerCount = n;
    while (this.passengers.length < n) {
      this.passengers.push({ name: '', age: 0, gender: 'MALE' });
    }
    this.passengers = this.passengers.slice(0, n);
  }

  submit(): void {
    if (!this.context || !this.auth.currentUser) return;
    const invalid = this.passengers.some(p => !p.name.trim() || p.age < 1 || p.age > 120);
    if (invalid) {
      this.error = 'Please fill valid passenger details (name, age 1-120)';
      return;
    }
    this.error = '';
    this.loading = true;
    const req: BookingRequest = {
      trainId: this.context.train.trainId,
      coachType: this.context.coachType,
      passengers: this.passengers.map(p => ({
        name: p.name.trim(),
        age: p.age,
        gender: p.gender.toUpperCase()
      }))
    };
    this.bookingService.createBooking(
      this.auth.currentUser.userId,
      this.context.travelDate,
      req
    ).subscribe({
      next: (res) => {
        this.confirmedBooking = res;
        this.success = true;
        sessionStorage.removeItem('bookingContext');
        this.loading = false;
      },
      error: (err) => {
        this.error = err.error?.message || err.message || 'Booking failed';
        this.loading = false;
      }
    });
  }

  backToSearch(): void {
    sessionStorage.removeItem('bookingContext');
    this.router.navigate(['/search']);
  }
}
