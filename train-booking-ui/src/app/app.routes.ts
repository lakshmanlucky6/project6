import { Routes } from '@angular/router';
import { authGuard } from './guards/auth.guard';

export const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: 'home', loadComponent: () => import('./pages/home/home.component').then(m => m.HomeComponent) },
  { path: 'login', loadComponent: () => import('./pages/login/login.component').then(m => m.LoginComponent) },
  { path: 'register', loadComponent: () => import('./pages/register/register.component').then(m => m.RegisterComponent) },
  { path: 'search', loadComponent: () => import('./pages/train-search/train-search.component').then(m => m.TrainSearchComponent) },
  { path: 'booking', loadComponent: () => import('./pages/booking/booking.component').then(m => m.BookingComponent), canActivate: [authGuard] },
  { path: 'history', loadComponent: () => import('./pages/booking-history/booking-history.component').then(m => m.BookingHistoryComponent), canActivate: [authGuard] },
  { path: '**', redirectTo: 'home' }
];
