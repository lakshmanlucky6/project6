import { Component, OnInit } from '@angular/core';
import { RouterLink } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../services/auth.service';
import { BookingService } from '../../services/booking.service';

interface BookingItem {
  bookingId: number;
  train?: { trainId: number; trainName?: string; trainNumber?: string };
  travelDate: string;
  coachType: string;
  status: string;
  totalCost?: number;
  passengers?: { name: string; seatNumber?: number }[];
}

@Component({
  selector: 'app-booking-history',
  standalone: true,
  imports: [RouterLink, FormsModule],
  templateUrl: './booking-history.component.html',
  styleUrl: './booking-history.component.css'
})
export class BookingHistoryComponent implements OnInit {
  bookings: BookingItem[] = [];
  loading = true;
  error = '';
  filterStatus = '';
  filterDate = '';
  filterTrain = '';

  constructor(public auth: AuthService, private bookingService: BookingService) {}

  ngOnInit(): void {
    this.load();
  }

  load(): void {
    if (!this.auth.currentUser) return;
    this.loading = true;
    this.error = '';
    this.bookingService.getBookingsByUserId(this.auth.currentUser.userId).subscribe({
      next: (data) => {
        this.bookings = data as unknown as BookingItem[];
        this.loading = false;
      },
      error: (err) => {
        this.error = err.error?.message || err.message || 'Failed to load bookings';
        this.loading = false;
      }
    });
  }

  get filteredBookings(): BookingItem[] {
    let list = this.bookings;
    if (this.filterStatus) {
      list = list.filter(b => b.status === this.filterStatus);
    }
    if (this.filterDate) {
      list = list.filter(b => b.travelDate === this.filterDate);
    }
    if (this.filterTrain) {
      const q = this.filterTrain.toLowerCase();
      list = list.filter(b =>
        b.train?.trainName?.toLowerCase().includes(q) ||
        b.train?.trainNumber?.toLowerCase().includes(q)
      );
    }
    return list;
  }

  resetFilters(): void {
    this.filterStatus = '';
    this.filterDate = '';
    this.filterTrain = '';
  }

  getPassengerNames(passengers: { name: string }[] | undefined): string {
    return passengers?.map(p => p.name).join(', ') ?? '';
  }

  cancel(bookingId: number): void {
    if (!this.auth.currentUser || !confirm('Cancel this booking?')) return;
    this.bookingService.cancelBooking(bookingId, this.auth.currentUser.userId).subscribe({
      next: () => this.load(),
      error: (err) => this.error = err.error?.message || err.message || 'Cancel failed'
    });
  }
}
