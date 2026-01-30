# Quick Start Guide

## Prerequisites
- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+

## Setup Steps

### 1. Database Setup
Create a MySQL database:
```sql
CREATE DATABASE train_booking_db;
```

### 2. Configure Application
Update `src/main/resources/application.properties`:
```properties
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
```

**Important:** Update the JWT secret key:
```properties
jwt.secret=your-secret-key-change-this-in-production-use-a-long-random-string-at-least-256-bits
```

### 3. Build and Run
```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 4. Access Swagger UI
Open your browser and navigate to:
```
http://localhost:8080/swagger-ui.html
```

### 5. Test the APIs

#### Step 1: Register a User
Use the `/api/auth/register` endpoint to create a new user account.

#### Step 2: Login
Use the `/api/auth/login` endpoint to get your JWT token.

#### Step 3: Authorize in Swagger
1. Click the "Authorize" button in Swagger UI
2. Enter: `Bearer <your-jwt-token>`
3. Click "Authorize"

#### Step 4: Search Trains
Use `/api/trains/search` to find trains. This will automatically initialize schedules.

#### Step 5: Create Booking
Use `/api/bookings` to book tickets.

## Sample Data (Optional)

You can insert sample train data using SQL:

```sql
INSERT INTO trains (train_number, train_name, source, destination, arrival_time, destination_time, running_days, categories) 
VALUES 
('12345', 'Rajdhani Express', 'Mumbai', 'Delhi', '08:00:00', '20:00:00', 'Monday,Wednesday,Friday', 
 '[{"type": "AC", "capacity": 50, "fare": 1200}, {"type": "Sleeper", "capacity": 100, "fare": 500}]'),
 
('67890', 'Shatabdi Express', 'Delhi', 'Mumbai', '06:00:00', '18:00:00', 'Tuesday,Thursday,Saturday', 
 '[{"type": "AC", "capacity": 40, "fare": 1500}, {"type": "Sleeper", "capacity": 80, "fare": 600}]');
```

## Troubleshooting

### Port Already in Use
Change the port in `application.properties`:
```properties
server.port=8081
```

### Database Connection Error
- Ensure MySQL is running
- Check username/password in `application.properties`
- Verify database exists

### JWT Token Issues
- Make sure you're including "Bearer " prefix in Authorization header
- Check token expiration (default: 24 hours)

## API Testing Tips

1. **Use Swagger UI** for interactive testing
2. **Postman/Insomnia** can also be used with the same endpoints
3. **Check logs** in console for detailed error messages
4. **Validate requests** - all endpoints have validation annotations

## Next Steps

- Review `API_DOCUMENTATION.md` for detailed API specifications
- Check `README.md` for project architecture details
- See `ProjectDocumentation.txt` for business requirements
