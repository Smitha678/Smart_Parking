# Smart Parking Management System

## Overview

The Smart Parking Management System is a Java-based application designed to automate and simplify parking lot operations. The system manages vehicle entry and exit, allocates parking slots based on vehicle type, calculates parking charges, generates receipts, and maintains parking history records.

The project demonstrates the practical application of Object-Oriented Programming principles, data structures, and file handling in Java.

## Features

* Vehicle parking and slot allocation
* Support for multiple vehicle types:

  * Bike
  * Car
  * Truck
* Automatic parking fee calculation
* Vehicle search functionality
* Display available parking slots
* Display occupied parking slots
* Revenue management
* Receipt generation
* Parking history maintenance using file handling

## Technologies Used

* Java
* Object-Oriented Programming (OOP)
* Collections Framework

  * ArrayList
  * HashMap
* File Handling

## System Design

### Vehicle Hierarchy

```text
Vehicle (Abstract Class)
│
├── Bike
├── Car
└── Truck
```

### Core Components

| Class               | Responsibility                         |
| ------------------- | -------------------------------------- |
| Main                | Application entry point                |
| ParkingSystem       | User interaction and menu management   |
| ParkingLot          | Parking operations and slot management |
| ParkingSlot         | Individual parking slot representation |
| Vehicle             | Base abstract vehicle class            |
| Bike, Car, Truck    | Vehicle type implementations           |
| Payment             | Parking fee calculation                |
| Ticket              | Ticket generation                      |
| parking_history.txt | Parking transaction records            |

## Parking Rates

| Vehicle Type | Rate Per Hour |
| ------------ | ------------- |
| Bike         | ₹20           |
| Car          | ₹50           |
| Truck        | ₹100          |

## Functionalities

### Park Vehicle

Allocates the first available slot based on vehicle type and stores vehicle information.

### Remove Vehicle

Calculates parking duration and charges, generates a receipt, updates revenue, and frees the parking slot.

### Search Vehicle

Locates a parked vehicle using its registration number.

### View Available Slots

Displays all currently available parking slots.

### View Occupied Slots

Displays information about occupied parking slots and parked vehicles.

### Revenue Tracking

Maintains the total revenue generated from parking fees.

### Parking History

Stores parking transaction details in a text file for future reference.

## How to Run the Project

### Compile the Project

```bash
javac *.java
```

### Run the Application

```bash
java Main
```

## Sample Parking History Record

```text
Vehicle Number: KA01AB1234 | Type: Car | Hours: 2 | Amount: ₹100
Vehicle Number: KA09XY5678 | Type: Bike | Hours: 1 | Amount: ₹20
Vehicle Number: KA11TR9090 | Type: Truck | Hours: 3 | Amount: ₹300
```

## Object-Oriented Programming Concepts Used

### Abstraction

The `Vehicle` class is implemented as an abstract class.

### Inheritance

The `Bike`, `Car`, and `Truck` classes inherit from the `Vehicle` class.

### Encapsulation

Class attributes are declared private and accessed through getter methods.

### Polymorphism

Different vehicle types are managed through a common `Vehicle` reference.

## Future Enhancements

* Graphical User Interface (GUI) using Java Swing or JavaFX
* Database integration using MySQL
* Online payment support
* User authentication and authorization
* Parking reservation system
* Real-time parking monitoring dashboard
* Report generation and analytics

## Author

Smitha

Computer Science Student | Java Developer
