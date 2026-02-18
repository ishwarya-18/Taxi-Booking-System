# 🚖 Taxi Booking System

A simple Java console-based Taxi Booking System that simulates taxi allocation based on distance, availability, and earnings.

---

## 📌 Features

* Book a taxi based on:

  * Nearest location
  * Taxi availability
  * Minimum earnings (tie-breaker)
* Automatic fare calculation
* Tracks:

  * Booking ID
  * Customer ID
  * Pickup & Drop points
  * Pickup & Drop time
  * Total earnings per taxi
* Displays complete booking history

---

## 🛠 Tech Stack

* Java
* Object-Oriented Programming (OOP)
* Collections (ArrayList)
* Git & GitHub

---

## 📂 Project Structure

TaxiBookingManagement
│
├── src/com/taxiBooking/
│   ├── Booking.java
│   ├── Taxi.java
│   └── TaxiBookingSystem.java
│
└── README.md

---

## 🚀 How It Works

1. User enters number of taxis.
2. User selects:

   * Book Taxi
   * Display Booking Details
   * Exit
3. System:

   * Finds nearest available taxi
   * Calculates fare
   * Assigns taxi
   * Updates earnings

---

## 💰 Fare Calculation Logic

* Base fare = 100
* First 5 km = Free
* After 5 km = 10 per km
* Each point difference = 15 km

---

## 🧠 Allocation Logic

Taxi is selected based on:

1. Availability at requested time
2. Minimum distance from pickup point
3. Minimum total earnings (if distance is same)

---

## ▶️ How To Run

1. Clone repository:

   git clone [https://github.com/ishwarya-18/Taxi-Booking-System.git](https://github.com/ishwarya-18/Taxi-Booking-System.git)

2. Open in Eclipse or any Java IDE.

3. Run TaxiBookingSystem.java.

---

## 👩‍💻 Author

Ishwarya Rajendran

---

## ⭐ Future Improvements

* Add cancellation feature
* Add dynamic pricing
* Add GUI version
* Store data in database
