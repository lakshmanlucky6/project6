export interface Train {
  trainId: number;
  trainNumber: string;
  trainName: string;
  origin: string;
  destination: string;
  runningDays: string;
  status: string;
  totalSeatsAC1: number;
  totalSeatsAC2: number;
  totalSeatsSleeper: number;
  totalSeatsGeneral: number;
  priceAC1: number;
  priceAC2: number;
  priceSleeper: number;
  priceGeneral: number;
}

export interface TrainSchedule {
  scheduleId: number;
  train: Train;
  travelDate: string;
  seatsSleeper?: string;
  seatsAC1?: string;
  seatsAC2?: string;
  seatsGeneral?: string;
}
