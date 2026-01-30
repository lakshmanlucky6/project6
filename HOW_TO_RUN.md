# How to Run the Project and Test APIs

## Prerequisites Checklist

Before running the project, ensure you have:

- ✅ **Java 17** or higher installed
  - Check: `java -version`
- ✅ **Maven 3.6+** installed
  - Check: `mvn -version`
- ✅ **MySQL 8.0+** installed and running
  - Check: MySQL service is running

---

## Step 1: Database Setup

### Option A: Automatic (Recommended)
The application will automatically create the database if it doesn't exist (configured in `application.properties`).

### Option B: Manual Setup
If you prefer to create it manually:

```sql
CREATE DATABASE train_booking_db;
```

### Verify Database Connection
Your current configuration in `application.properties`:
- **Database:** `train_booking_db`
- **Username:** `root`
- **Password:** `Admin`
- **Host:** `localhost:3306`

**If your MySQL credentials are different**, update `src/main/resources/application.properties`:
```properties
spring.datasource.username=your_username
spring.datasource.password=your_password
```

---

## Step 2: Build the Project

Open terminal/command prompt in the project root directory and run:

```bash
# Clean and build the project
mvn clean install
```

This will:
- Download all dependencies
- Compile the code
- Run tests (if any)
- Create the JAR file

**Expected output:** `BUILD SUCCESS`

---

## Step 3: Run the Application

### Option A: Using Maven (Recommended for Development)
```bash
mvn spring-boot:run
```

### Option B: Using Java (After building)
```bash
java -jar target/train-booking-system-1.0.0.jar
```

### Option C: Run from IDE
1. Open the project in your IDE (IntelliJ IDEA, Eclipse, VS Code)
2. Right-click on `TrainBookingApplication.java`
3. Select "Run" or "Debug"

### Expected Output
You should see:
```
Started TrainBookingApplication in X.XXX seconds
```

The application will be running on: **http://localhost:8080**

---

## Step 4: Access Swagger UI (API Documentation)

Once the application is running:

1. **Open your web browser**
2. **Navigate to:** `http://localhost:8080/swagger-ui.html`

You should see the Swagger UI interface with all available APIs organized by tags:
- **Authentication** - Register and Login APIs
- **Trains** - Train search and schedule APIs
- **Bookings** - Booking management APIs

---

## Step 5: Test the APIs

### Method 1: Using Swagger UI (Easiest)

#### 5.1 Register a New User

1. In Swagger UI, find **"Authentication"** section
2. Click on **`POST /api/auth/register`**
3. Click **"Try it out"**
4. Enter sample data:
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
5. Click **"Execute"**
6. **Copy the token** from the response (you'll need it for protected endpoints)

#### 5.2 Login (Alternative to Register)

1. Click on **`POST /api/auth/login`**
2. Click **"Try it out"**
3. Enter credentials:
```json
{
  "username": "john_doe",
  "password": "password123"
}
```
4. Click **"Execute"**
5. **Copy the token** from the response

#### 5.3 Authorize in Swagger

1. Click the **"Authorize"** button (top right, lock icon)
2. In the "Value" field, enter: `Bearer <your-token>`
   - Example: `Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...`
3. Click **"Authorize"**
4. Click **"Close"**

Now you can test protected endpoints!

#### 5.4 Search Trains

1. Click on **`POST /api/trains/search`** (under Trains section)
2. Click **"Try it out"**
3. Enter search criteria:
```json
{
  "source": "Mumbai",
  "destination": "Delhi",
  "date": "2026-02-15"
}
```
4. Click **"Execute"**

**Note:** If no trains exist, you'll get an empty array. You need to add train data first (see Step 6).

#### 5.5 Create a Booking

1. Click on **`POST /api/bookings`** (under Bookings section)
2. Click **"Try it out"**
3. Enter booking data:
```json
{
  "scheduleId": 1,
  "coachType": "AC",
  "passengers": [
    {
      "name": "John Doe",
      "age": 30,
      "gender": "Male"
    }
  ]
}
```
4. Click **"Execute"**

#### 5.6 View Your Bookings

1. Click on **`GET /api/bookings`**
2. Click **"Try it out"**
3. Click **"Execute"**
4. You'll see all your bookings

---

### Method 2: Using cURL (Command Line)

#### Register User
```bash
curl -X POST "http://localhost:8080/api/auth/register" \
  -H "Content-Type: application/json" \
  -d '{
    "username": "john_doe",
    "password": "password123",
    "email": "john@example.com",
    "fullName": "John Doe",
    "dob": "1990-01-15",
    "gender": "Male"
  }'
```

#### Login
```bash
curl -X POST "http://localhost:8080/api/auth/login" \
  -H "Content-Type: application/json" \
  -d '{
    "username": "john_doe",
    "password": "password123"
  }'
```

#### Search Trains (No Auth Required)
```bash
curl -X POST "http://localhost:8080/api/trains/search" \
  -H "Content-Type: application/json" \
  -d '{
    "source": "Mumbai",
    "destination": "Delhi",
    "date": "2026-02-15"
  }'
```

#### Create Booking (Auth Required)
```bash
curl -X POST "http://localhost:8080/api/bookings" \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN_HERE" \
  -d '{
    "scheduleId": 1,
    "coachType": "AC",
    "passengers": [
      {
        "name": "John Doe",
        "age": 30,
        "gender": "Male"
      }
    ]
  }'
```

---

### Method 3: Using Postman

1. **Import Collection:**
   - Create a new collection in Postman
   - Add all endpoints manually or use the Swagger JSON

2. **Set Base URL:** `http://localhost:8080`

3. **For Protected Endpoints:**
   - Go to "Authorization" tab
   - Select "Bearer Token"
   - Paste your JWT token

---

## Step 6: Add Sample Train Data (Optional)

To test train search, you need train data. You can add it via SQL:

```sql
USE train_booking_db;

INSERT INTO trains (train_number, train_name, source, destination, arrival_time, destination_time, running_days, categories) 
VALUES 
('12345', 'Rajdhani Express', 'Mumbai', 'Delhi', '08:00:00', '20:00:00', 'Monday,Wednesday,Friday', 
 '[{"type": "AC", "capacity": 50, "fare": 1200}, {"type": "Sleeper", "capacity": 100, "fare": 500}]'),
 
('67890', 'Shatabdi Express', 'Delhi', 'Mumbai', '06:00:00', '18:00:00', 'Tuesday,Thursday,Saturday', 
 '[{"type": "AC", "capacity": 40, "fare": 1500}, {"type": "Sleeper", "capacity": 80, "fare": 600}]');
```

**Note:** The application uses `spring.jpa.hibernate.ddl-auto=create`, which will recreate tables on restart. For production, change this to `update`.

---

## Troubleshooting

### Issue: Port 8080 Already in Use

**Solution:** Change the port in `application.properties`:
```properties
server.port=8081
```
Then access Swagger at: `http://localhost:8081/swagger-ui.html`

### Issue: Database Connection Failed

**Check:**
1. MySQL service is running
2. Username/password in `application.properties` is correct
3. Database exists (or `createDatabaseIfNotExist=true` is set)

**Test connection:**
```bash
mysql -u root -p
```

### Issue: Maven Build Fails

**Solutions:**
1. Check internet connection (Maven downloads dependencies)
2. Clear Maven cache: `mvn clean`
3. Update Maven: `mvn -U clean install`

### Issue: JWT Token Not Working

**Check:**
1. Token is not expired (default: 24 hours)
2. Include "Bearer " prefix: `Bearer <token>`
3. Token copied completely (no truncation)

### Issue: No Trains Found

**Solution:** Add train data using SQL (see Step 6) or create an admin API endpoint to add trains.

---

## Quick Test Flow

1. ✅ Start MySQL
2. ✅ Run: `mvn spring-boot:run`
3. ✅ Open: `http://localhost:8080/swagger-ui.html`
4. ✅ Register/Login → Copy token
5. ✅ Authorize in Swagger with token
6. ✅ Search trains → Create booking → View bookings

---

## API Endpoints Summary

| Method | Endpoint | Auth Required | Description |
|--------|----------|----------------|-------------|
| POST | `/api/auth/register` | No | Register new user |
| POST | `/api/auth/login` | No | User login |
| POST | `/api/trains/search` | No | Search trains |
| GET | `/api/trains/{id}/schedules` | Yes | Get train schedules |
| POST | `/api/bookings` | Yes | Create booking |
| GET | `/api/bookings` | Yes | Get user bookings |
| GET | `/api/bookings/{id}` | Yes | Get booking details |
| PUT | `/api/bookings/{id}/cancel` | Yes | Cancel booking |

---

## Additional Resources

- **Swagger UI:** `http://localhost:8080/swagger-ui.html`
- **API Docs (JSON):** `http://localhost:8080/api-docs`
- **Project README:** See `README.md`
- **API Documentation:** See `API_DOCUMENTATION.md`

---

## Need Help?

If you encounter any issues:
1. Check the console logs for error messages
2. Verify all prerequisites are installed
3. Ensure MySQL is running and accessible
4. Check that port 8080 is not in use

Happy Testing! 🚀
