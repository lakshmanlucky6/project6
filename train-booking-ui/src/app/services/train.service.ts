import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Train, TrainSchedule } from '../models/train.model';

const API = 'http://localhost:8080';

@Injectable({ providedIn: 'root' })
export class TrainService {
  constructor(private http: HttpClient) {}

  getAllTrains(): Observable<Train[]> {
    return this.http.get<Train[]>(`${API}/api/train`);
  }

  getTrainById(id: number): Observable<Train> {
    return this.http.get<Train>(`${API}/api/train/${id}`);
  }

  searchTrains(origin: string, destination: string, date: string): Observable<TrainSchedule[]> {
    const params = { origin, destination, date };
    return this.http.get<TrainSchedule[]>(`${API}/api/train/search`, { params });
  }
}
