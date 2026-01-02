# 🏨 Hotel Reservation System (Java + JDBC + MySQL)

A **console-based Hotel Reservation System** developed using **Core Java**, **JDBC**, and **MySQL**.  
This project demonstrates how Java applications interact with a relational database using JDBC to perform **CRUD operations**.

---

## 📌 Project Overview

The Hotel Reservation System allows users to:
- Reserve a hotel room
- View all reservations
- Retrieve room details using reservation ID
- Update existing reservations
- Delete reservations
- Exit the system gracefully

This project follows a **menu-driven approach** and runs entirely in the console.

---

## 🛠️ Technologies Used

- **Java (Core Java)** - JDK 8 or higher
- **JDBC (Java Database Connectivity)**
- **MySQL Database**
- **MySQL Connector/J (JDBC Driver)**

---

## 🗂️ Database Design

### Database Name
`hotel_db`

### Schema
The project uses a single table named `reservations`.

```sql
CREATE TABLE reservations (
    reservation_id INT AUTO_INCREMENT PRIMARY KEY,
    guest_name VARCHAR(255) NOT NULL,
    room_number INT NOT NULL,
    contact_number VARCHAR(20) NOT NULL,
    reservation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

**Column Details:**
- `reservation_id`: Unique identifier (Primary Key).
- `guest_name`: Name of the guest.
- `room_number`: Room number assigned.
- `contact_number`: Contact details of the guest.
- `reservation_date`: Automatic timestamp of when the reservation was made.

---

## 🚀 How to Run

### Prerequisites
1.  **Java Development Kit (JDK)** installed.
2.  **MySQL Server** installed and running.
3.  **MySQL Connector/J** JAR file (added to your classpath).

### Step 1: Database Setup
You can set up the database using the provided SQL script:
1.  Open your terminal or MySQL Workbench.
2.  Run the following command:
    ```sh
    mysql -u root -p < setup_database.sql
    ```
    *(Or copy-paste the contents of `setup_database.sql` into a query window and execute it.)*

### Step 2: Configure Database Credentials
Open `HotelReservationSystem.java` and ensure the following constants match your MySQL setup:
```java
private static final String url = "jdbc:mysql://localhost:3306/hotel_db";
private static final String username = "root";
private static final String password = "YOUR_PASSWORD"; // Update this!
```

### Step 3: Compass & Run
Compile the Java file (ensure the MySQL connector JAR is in your classpath):
```sh
javac HotelReservationSystem.java
```

Run the application:
```sh
java -cp .;mysql-connector-j-8.x.x.jar HotelReservationSystem
```
*(Note: Replace `mysql-connector-j-8.x.x.jar` with the actual name/path of your driver jar.)*

---

## 🎮 Usage 

Once running, follow the on-screen menu:
1.  **Reserve a room**: Enter guest details to save a new reservation.
2.  **View Reservations**: Displays a formatted list of all current records.
3.  **Get Room Number**: Search for a specific room by ID and Guest Name.
4.  **Update Reservations**: Modify details for an existing reservation ID.
5.  **Delete Reservations**: Remove a reservation from the database.
0.  **Exit**: Close the application.
