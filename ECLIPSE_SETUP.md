# Eclipse Setup Guide for Train Booking System

## Required Folder Structure

Your project should have the following structure:

```
sprint6/
├── .classpath                    ✅ Eclipse classpath configuration
├── .project                      ✅ Eclipse project file
├── .settings/                     ✅ Eclipse settings folder
│   ├── org.eclipse.jdt.core.prefs
│   ├── org.eclipse.m2e.core.prefs
│   ├── org.eclipse.core.resources.prefs
│   └── org.springframework.ide.eclipse.prefs
├── .gitignore                    ✅ Git ignore file
├── pom.xml                       ✅ Maven configuration
├── src/
│   ├── main/
│   │   ├── java/                 ✅ Source code
│   │   │   └── com/trainbooking/
│   │   └── resources/            ✅ Configuration files
│   │       └── application.properties
│   └── test/
│       └── java/                 ✅ Test code (can be empty)
├── target/                       ✅ Build output (auto-generated)
└── [Documentation files]
```

---

## Step-by-Step: Import Project into Eclipse

### Method 1: Import Existing Maven Project (Recommended)

1. **Open Eclipse IDE**

2. **File → Import**
   - Select: `Maven → Existing Maven Projects`
   - Click **Next**

3. **Select Root Directory**
   - Browse to: `C:\Users\chend\Downloads\sprint6`
   - Eclipse should detect `pom.xml`
   - Click **Next**

4. **Maven Project Settings**
   - Ensure `pom.xml` is checked
   - Click **Finish**

5. **Wait for Import**
   - Eclipse will download Maven dependencies
   - This may take a few minutes
   - Check the bottom-right progress bar

6. **Verify Project Structure**
   - Right-click project → **Refresh**
   - You should see:
     - `src/main/java` (with all packages)
     - `src/main/resources`
     - `src/test/java`
     - `Maven Dependencies` folder

---

### Method 2: If Import Doesn't Work

1. **File → New → Project**
   - Select: `Java Project`
   - Click **Next**

2. **Project Name**
   - Name: `sprint6`
   - **Uncheck** "Use default location"
   - Location: `C:\Users\chend\Downloads\sprint6`
   - Click **Next**

3. **Java Settings**
   - Source folders: `src/main/java`
   - Output folder: `target/classes`
   - Click **Finish**

4. **Convert to Maven Project**
   - Right-click project → **Configure → Convert to Maven Project**
   - Eclipse will read `pom.xml`

5. **Update Project**
   - Right-click project → **Maven → Update Project**
   - Check "Force Update of Snapshots/Releases"
   - Click **OK**

---

## Configure Java Version

1. **Right-click project → Properties**

2. **Java Build Path**
   - Go to **Libraries** tab
   - Expand **Modulepath**
   - Check JRE is **JavaSE-17**
   - If not, click **Edit** → Select **JavaSE-17**

3. **Java Compiler**
   - Go to **Java Compiler** section
   - Set **Compiler compliance level** to **17**
   - Click **Apply and Close**

---

## Fix Common Eclipse Issues

### Issue 1: Maven Dependencies Not Downloading

**Solution:**
1. Right-click project → **Maven → Update Project**
2. Check "Force Update of Snapshots/Releases"
3. Click **OK**
4. Wait for download to complete

### Issue 2: Project Shows Errors (Red X)

**Solution:**
1. Right-click project → **Maven → Update Project**
2. Right-click project → **Refresh**
3. **Project → Clean** → Select your project → **Clean**
4. **Project → Build Project**

### Issue 3: Cannot Find Spring Boot Classes

**Solution:**
1. Verify `pom.xml` is correct
2. Right-click `pom.xml` → **Maven → Reload Project**
3. Check **Maven Dependencies** folder has Spring Boot jars

### Issue 4: Application Won't Run

**Solution:**
1. Right-click `TrainBookingApplication.java`
2. **Run As → Java Application**
3. If option doesn't appear:
   - Right-click project → **Run As → Maven Build**
   - Goals: `spring-boot:run`
   - Click **Run**

---

## Running the Application in Eclipse

### Option 1: Run as Java Application
1. Open `TrainBookingApplication.java`
2. Right-click → **Run As → Java Application**
3. Check **Console** tab for startup logs

### Option 2: Run as Spring Boot App
1. Right-click project → **Run As → Spring Boot App**
2. (Requires Spring Tools plugin)

### Option 3: Run via Maven
1. Right-click project → **Run As → Maven Build...**
2. Goals: `spring-boot:run`
3. Click **Run**

---

## Verify Setup

### Check 1: Project Structure
- ✅ `src/main/java` exists
- ✅ `src/main/resources` exists
- ✅ `src/test/java` exists
- ✅ `Maven Dependencies` folder visible

### Check 2: No Compilation Errors
- ✅ No red X on project
- ✅ No red X on Java files
- ✅ All imports resolve correctly

### Check 3: Application Runs
- ✅ Console shows: `Started TrainBookingApplication`
- ✅ No errors in console
- ✅ Swagger UI accessible at `http://localhost:8080/swagger-ui.html`

---

## Required Eclipse Plugins

### Essential:
- **Maven Integration (m2e)** - Usually pre-installed
- **Java Development Tools (JDT)** - Pre-installed

### Recommended:
- **Spring Tools 4** (Spring Tool Suite)
  - Install via: **Help → Eclipse Marketplace**
  - Search: "Spring Tools 4"
  - Provides Spring Boot support

---

## Quick Troubleshooting Checklist

- [ ] Java 17 installed and configured in Eclipse
- [ ] Maven is configured (Window → Preferences → Maven)
- [ ] Project is refreshed (F5)
- [ ] Maven dependencies downloaded
- [ ] MySQL is running
- [ ] Database credentials correct in `application.properties`
- [ ] Port 8080 is not in use

---

## Still Having Issues?

1. **Delete and Re-import:**
   - Close Eclipse
   - Delete `.classpath` and `.project` files
   - Re-import as Maven project

2. **Check Eclipse Console:**
   - Look for error messages
   - Check Maven build output

3. **Verify pom.xml:**
   - Right-click `pom.xml` → **Open With → Text Editor**
   - Ensure XML is valid

4. **Update Maven:**
   - Right-click project → **Maven → Update Project**
   - Force update dependencies

---

## Success Indicators

✅ Project imports without errors
✅ All Java files compile
✅ Maven Dependencies folder populated
✅ Application runs successfully
✅ Swagger UI accessible

Your project should now be ready to run in Eclipse! 🚀
