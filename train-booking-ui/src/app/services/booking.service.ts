import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Booking, BookingRequest } from '../models/booking.model';

const API = 'http://localhost:8080/booking';

@Injectable({ providedIn: 'root' })
export class BookingService {
  constructor(private http: HttpClient) {}

  getBookingsByUserId(userId: number): Observable<Booking[]> {
    return this.http.get<Booking[]>(`${API}/all/${userId}`);
  }

  getBookingById(bookingId: number): Observable<Booking> {
    return this.http.get<Booking>(`${API}/id/${bookingId}`);
  }

  createBooking(userId: number, date: string, req: BookingRequest): Observable<Booking> {
    return this.http.post<Booking>(`${API}/add/${userId}/date/${date}`, req);
  }

  cancelBooking(bookingId: number, userId: number): Observable<string> {
    return this.http.put<string>(`${API}/cancel/${bookingId}/user/${userId}`, {});
  }
}
