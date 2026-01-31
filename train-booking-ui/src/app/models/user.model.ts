export interface UserResponse {
  userId: number;
  firstName: string;
  lastName: string;
  email: string;
  role: string;
}

export interface LoginRequest {
  email: string;
  password: string;
}

export interface RegisterRequest {
  firstName: string;
  lastName: string;
  email: string;
  password: string;
  mobileNumber: string;
  gender: string;
  dateOfBirth: string;
  role?: string;
}
