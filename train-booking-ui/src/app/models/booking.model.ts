export interface Passenger {
  passengerId?: number;
  name: string;
  age: number;
  gender: string;
  seatNumber?: number;
}

export interface PassengerRequest {
  name: string;
  age: number;
  gender: string;
}

export interface BookingRequest {
  trainId: number;
  coachType: string;
  passengers: PassengerRequest[];
}

export interface Booking {
  bookingId?: number;
  train?: { trainId: number; trainName?: string; trainNumber?: string };
  coachType?: string;
  status?: string;
  totalCost?: number;
  travelDate?: string;
  passengers?: Passenger[];
}

export interface BookingResponse {
  bookingId: number;
  trainName: string;
  trainNumber: string;
  travelDate: string;
  status: string;
  totalCost: number;
  passengers: { name: string; seatNumber: number }[];
}
