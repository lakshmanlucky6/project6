# API Documentation - Train Booking & Management System

## Base URL
```
http://localhost:8080
```

## Swagger UI
Access the interactive API documentation at:
```
http://localhost:8080/swagger-ui.html
```

## Authentication

All protected endpoints require JWT authentication. Include the token in the Authorization header:
```
Authorization: Bearer <your-jwt-token>
```

---

## 1. Authentication APIs

### 1.1 Register User
**POST** `/api/auth/register`

**Request Body:**
```json
{
  "username": "john_doe",
  "password": "password123",
  "email": "john@example.com",
  "fullName": "John Doe",
  "dob": "1990-01-15",
  "gender": "Male"
}
```

**Response:**
```json
{
  "success": true,
  "message": "User registered successfully",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "username": "john_doe",
    "email": "john@example.com",
    "role": "USER",
    "userId": 1
  }
}
```

### 1.2 Login
**POST** `/api/auth/login`

**Request Body:**
```json
{
  "username": "john_doe",
  "password": "password123"
}
```

**Response:**
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "username": "john_doe",
    "email": "john@example.com",
    "role": "USER",
    "userId": 1
  }
}
```

---

## 2. Train APIs

### 2.1 Search Trains
**POST** `/api/trains/search`

**No Authentication Required**

**Request Body:**
```json
{
  "source": "Mumbai",
  "destination": "Delhi",
  "date": "2026-02-15"
}
```

**Response:**
```json
{
  "success": true,
  "message": "Success",
  "data": [
    {
      "trainId": 1,
      "trainNumber": "12345",
      "trainName": "Rajdhani Express",
      "source": "Mumbai",
      "destination": "Delhi",
      "arrivalTime": "08:00:00",
      "destinationTime": "20:00:00",
      "runningDays": "Monday,Wednesday,Friday",
      "categories": [
        {
          "type": "AC",
          "capacity": 50,
          "fare": 1200
        },
        {
          "type": "Sleeper",
          "capacity": 100,
          "fare": 500
        }
      ],
      "schedules": [
        {
          "scheduleId": 1,
          "trainId": 1,
          "date": "2026-02-15",
          "coachType": "AC",
          "availableSeats": 50,
          "totalSeats": 50,
          "fare": 1200
        },
        {
          "scheduleId": 2,
          "trainId": 1,
          "date": "2026-02-15",
          "coachType": "Sleeper",
          "availableSeats": 100,
          "totalSeats": 100,
          "fare": 500
        }
      ]
    }
  ]
}
```

**Note:** This endpoint automatically initializes train schedules if they don't exist for the specified date.

### 2.2 Get Train Schedules
**GET** `/api/trains/{trainId}/schedules?date=2026-02-15`

**Authentication Required**

**Response:**
```json
{
  "success": true,
  "message": "Success",
  "data": [
    {
      "scheduleId": 1,
      "trainId": 1,
      "date": "2026-02-15",
      "coachType": "AC",
      "availableSeats": 45,
      "totalSeats": 50,
      "fare": 1200
    }
  ]
}
```

---

## 3. Booking APIs

### 3.1 Create Booking
**POST** `/api/bookings`

**Authentication Required**

**Request Body:**
```json
{
  "scheduleId": 1,
  "coachType": "AC",
  "passengers": [
    {
      "name": "John Doe",
      "age": 30,
      "gender": "Male"
    },
    {
      "name": "Jane Doe",
      "age": 28,
      "gender": "Female"
    }
  ]
}
```

**Response:**
```json
{
  "success": true,
  "message": "Booking created successfully",
  "data": {
    "bookingId": 1,
    "userId": 1,
    "trainId": 1,
    "trainNumber": "12345",
    "trainName": "Rajdhani Express",
    "source": "Mumbai",
    "destination": "Delhi",
    "travelDate": "2026-02-15",
    "coachType": "AC",
    "bookedSeats": [0, 1],
    "totalFare": 2400,
    "bookingStatus": "CONFIRMED",
    "passengers": [
      {
        "passengerId": 1,
        "name": "John Doe",
        "age": 30,
        "gender": "Male"
      },
      {
        "passengerId": 2,
        "name": "Jane Doe",
        "age": 28,
        "gender": "Female"
      }
    ]
  }
}
```

**Note:** The system tries to allocate consecutive seats. If not available, it allocates the closest available seats.

### 3.2 Get User Bookings
**GET** `/api/bookings`

**Authentication Required**

**Response:**
```json
{
  "success": true,
  "message": "Success",
  "data": [
    {
      "bookingId": 1,
      "userId": 1,
      "trainId": 1,
      "trainNumber": "12345",
      "trainName": "Rajdhani Express",
      "source": "Mumbai",
      "destination": "Delhi",
      "travelDate": "2026-02-15",
      "coachType": "AC",
      "bookedSeats": [0, 1],
      "totalFare": 2400,
      "bookingStatus": "CONFIRMED",
      "passengers": [...]
    }
  ]
}
```

### 3.3 Get Booking by ID
**GET** `/api/bookings/{bookingId}`

**Authentication Required**

**Response:**
```json
{
  "success": true,
  "message": "Success",
  "data": {
    "bookingId": 1,
    "userId": 1,
    "trainId": 1,
    "trainNumber": "12345",
    "trainName": "Rajdhani Express",
    "source": "Mumbai",
    "destination": "Delhi",
    "travelDate": "2026-02-15",
    "coachType": "AC",
    "bookedSeats": [0, 1],
    "totalFare": 2400,
    "bookingStatus": "CONFIRMED",
    "passengers": [...]
  }
}
```

### 3.4 Cancel Booking
**PUT** `/api/bookings/{bookingId}/cancel`

**Authentication Required**

**Response:**
```json
{
  "success": true,
  "message": "Booking cancelled successfully",
  "data": {
    "bookingId": 1,
    "bookingStatus": "CANCELLED",
    ...
  }
}
```

**Note:** Cancelling a booking frees up the seats automatically.

---

## Error Responses

### Validation Error (400)
```json
{
  "success": false,
  "message": "Validation failed",
  "data": {
    "username": "Username is required",
    "email": "Email should be valid"
  }
}
```

### Unauthorized (401)
```json
{
  "success": false,
  "message": "Invalid username or password"
}
```

### Not Found (404)
```json
{
  "success": false,
  "message": "Train not found with ID: 1"
}
```

### Bad Request (400)
```json
{
  "success": false,
  "message": "Not enough seats available. Available: 5"
}
```

---

## Key Features

1. **Dynamic Schedule Initialization**: Schedules are created automatically when searching for trains
2. **Intelligent Seat Allocation**: Tries to keep groups together by allocating consecutive seats
3. **JWT Authentication**: Secure token-based authentication
4. **Comprehensive Error Handling**: Detailed error messages for all scenarios
5. **Swagger Documentation**: Interactive API documentation available

---

## Testing with Swagger

1. Start the application
2. Navigate to `http://localhost:8080/swagger-ui.html`
3. Use the "Authorize" button to add your JWT token (after login)
4. Test all endpoints interactively

---

## Sample Test Flow

1. **Register a user** → Get JWT token
2. **Search trains** → Get available trains with schedules
3. **Create booking** → Book tickets (use scheduleId from search results)
4. **View bookings** → See all your bookings
5. **Cancel booking** → Cancel if needed (seats are freed automatically)
