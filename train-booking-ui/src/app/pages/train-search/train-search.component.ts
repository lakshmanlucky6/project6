import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { TrainService } from '../../services/train.service';
import { TrainSchedule } from '../../models/train.model';

@Component({
  selector: 'app-train-search',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './train-search.component.html',
  styleUrl: './train-search.component.css'
})
export class TrainSearchComponent {
  origin = '';
  destination = '';
  date = '';
  results: TrainSchedule[] = [];
  loading = false;
  error = '';
  expandedId: number | null = null;

  constructor(private trainService: TrainService, private router: Router) {}

  search(): void {
    this.error = '';
    this.results = [];
    if (!this.origin.trim() || !this.destination.trim() || !this.date) {
      this.error = 'Please fill origin, destination and date';
      return;
    }
    this.loading = true;
    this.trainService.searchTrains(this.origin.trim(), this.destination.trim(), this.date).subscribe({
      next: (data) => {
        this.results = data;
        this.loading = false;
      },
      error: (err) => {
        this.error = err.error?.message || err.message || 'Search failed';
        this.loading = false;
      }
    });
  }

  countAvailable(seatStr: string | undefined): number {
    if (!seatStr) return 0;
    return seatStr.split(',').filter(s => s === '0').length;
  }

  toggleExpand(id: number): void {
    this.expandedId = this.expandedId === id ? null : id;
  }

  book(schedule: TrainSchedule, coachType: string): void {
    const data = {
      scheduleId: schedule.scheduleId,
      train: schedule.train,
      travelDate: this.date,
      coachType
    };
    sessionStorage.setItem('bookingContext', JSON.stringify(data));
    this.router.navigate(['/booking']);
  }
}
