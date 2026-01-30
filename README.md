# Train Booking & Management System

A comprehensive Spring Boot application for train booking and management with dynamic schedule initialization and intelligent seat allocation.

## Tech Stack

- **Spring Boot**: 3.5.9
- **Java**: 17
- **Database**: MySQL
- **Security**: JWT Authentication
- **Build Tool**: Maven
- **Libraries**: Lombok, JPA, Jackson, Swagger/OpenAPI

## Project Structure

```
src/main/java/com/trainbooking/
├── TrainBookingApplication.java          # Main application class
├── config/
│   └── JacksonConfig.java                # ObjectMapper bean configuration
├── dto/
│   └── CategoryDTO.java                  # Data transfer object for train categories
├── entity/
│   ├── User.java                         # User entity
│   ├── Train.java                        # Train template entity
│   ├── TrainSchedule.java               # Daily operational schedule entity
│   ├── Booking.java                      # Booking entity
│   └── Passenger.java                    # Passenger entity
├── enums/
│   ├── Role.java                         # User roles (USER, ADMIN)
│   └── BookingStatus.java                # Booking statuses
├── repository/
│   ├── UserRepository.java
│   ├── TrainRepository.java
│   ├── TrainScheduleRepository.java
│   ├── BookingRepository.java
│   └── PassengerRepository.java
└── service/
    ├── TrainScheduleService.java         # Dynamic train schedule initialization
    ├── SeatAllocationService.java        # Dynamic seat allocation logic
    └── TrainSearchService.java           # Train search with auto-initialization
```

## Key Features

### 1. Dynamic Train Schedule Initialization
- Automatically creates `TrainSchedule` entries when users search for trains
- Initializes seat arrays based on train category capacities
- Prevents duplicate schedule creation

### 2. Intelligent Seat Allocation
- Tries to allocate consecutive seats for groups
- Falls back to closest available seats if consecutive seats aren't available
- Updates seat arrays in real-time

### 3. Database Design
- **User**: Authentication and user profiles
- **Train**: Train templates with routes and categories
- **TrainSchedule**: Daily operational data with seat availability
- **Booking**: Booking records with seat assignments
- **Passenger**: Passenger details linked to bookings

## Setup Instructions

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+

### Configuration

1. **Update `application.properties`**:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/train_booking_db
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

2. **Update JWT Secret**:
   ```properties
   jwt.secret=your-secret-key-change-this-in-production
   ```

### Running the Application

```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### API Documentation

Once running, access Swagger UI at:
```
http://localhost:8080/swagger-ui.html
```

## Core Logic Implementation

### Dynamic Train Initiation Flow

1. User searches for trains: Source → Destination on Date X
2. System extracts day name (e.g., "Tuesday") from Date X
3. Queries `Train` table matching source, destination, and running days
4. For each matching train, checks if `TrainSchedule` exists for that date
5. If not exists:
   - Parses `categories` JSON from `Train` entity
   - Creates `TrainSchedule` entry for each category
   - Initializes `seatArray` with 1s (empty) based on capacity

### Seat Allocation Flow

1. User requests booking for N passengers
2. System scans `seatArray` for consecutive empty seats (1s)
3. If consecutive seats found → allocate them
4. If not found → allocate closest available seats
5. Update `seatArray` indices from 1 (empty) to 0 (booked)
6. Save booking with allocated seat indices

## Database Schema

### Train Categories JSON Format
```json
[
  {"type": "AC", "capacity": 50, "fare": 1200},
  {"type": "Sleeper", "capacity": 100, "fare": 500}
]
```

### Seat Array Format
```json
[1, 1, 0, 1, 0, 0, 1, ...]
```
- `1` = Empty seat
- `0` = Booked seat

## Product Backlog Items

- ✅ **US_UI_001**: Train search and seat availability display
- ✅ **US_UI_002**: Ticket booking interface with passenger details
- ✅ **US_UI_003**: Search and filter booking history
- ✅ **US_Prog_005**: Sorting trains by departure time
- ✅ **US_Prog_007**: Dynamic seat allocation logic (keep groups together)
- ✅ **US_SQL_009**: Generate train occupancy reports
- ✅ **US_SQL_010**: List trains with available seats greater than zero

## Next Steps

1. Implement REST controllers for API endpoints
2. Add JWT authentication and security configuration
3. Create DTOs for request/response objects
4. Implement exception handling and validation
5. Add unit and integration tests
6. Implement booking service and controller logic

## Notes

- The `TrainSchedule` entity uses a unique constraint on `(train_id, date, coach_type)` to prevent duplicates
- Seat arrays are stored as JSON strings for flexibility
- The system automatically initializes schedules on-demand during search operations
- All services use `@Transactional` for data consistency
"# project6" 
