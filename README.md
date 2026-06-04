# Vehicle Rental System

<div align="center">

[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)](https://www.oracle.com/java/)
[![Status](https://img.shields.io/badge/Status-Active-success?style=for-the-badge)](https://github.com)
[![License](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)](LICENSE)

A comprehensive command-line based vehicle rental management system built with Java. Manage vehicle inventory, customer rentals, and track rental transactions efficiently.

[Features](#features) • [Installation](#installation) • [Usage](#usage) • [Architecture](#architecture) • [Contributing](#contributing)

</div>

---

## 📋 Overview

Vehicle Rental System is a robust Java application that enables efficient management of vehicle rentals. It provides functionality to add vehicles to inventory, manage customer rentals, track rental transactions, and maintain a complete rental history. The system supports multiple vehicle types including cars and bikes.

### Key Highlights
- ✅ Multi-vehicle type support (Cars & Bikes)
- ✅ Real-time vehicle availability tracking
- ✅ Complete rental transaction management
- ✅ Detailed rental history
- ✅ User-friendly command-line interface
- ✅ Input validation and error handling

---

## 🎯 Features

### 1. **Vehicle Management**
   - Add new vehicles to the rental fleet
   - Support for multiple vehicle types:
     - **Cars**: Track seating capacity
     - **Bikes**: Track engine capacity
   - Track real-time availability status

### 2. **Rental Operations**
   - Rent vehicles to customers with complete details
   - Automatic calculation of rental costs
   - Validation of rental parameters
   - Detailed rental confirmations

### 3. **Return Management**
   - Process vehicle returns
   - Display rental cost summary
   - Update vehicle availability status

### 4. **Rental History**
   - View all active rentals
   - Track customer and vehicle information
   - Review rental durations and costs

### 5. **Data Tracking**
   - Customer information management
   - Vehicle inventory overview
   - Available vehicles listing

---

## 🏗️ Architecture

### Class Structure

```
VehicleRentalSystem (Main)
├── Vehicle (Abstract Base)
│   ├── Car
│   └── Bike
├── Customer
├── Rental
└── VehicleRentalSystem (Controller)
```

### Class Descriptions

| Class | Purpose |
|-------|---------|
| **Vehicle** | Base class representing any vehicle with common properties |
| **Car** | Extends Vehicle; adds seating capacity attribute |
| **Bike** | Extends Vehicle; adds engine capacity attribute |
| **Customer** | Represents a rental customer with contact info |
| **Rental** | Represents a rental transaction with cost calculation |
| **VehicleRentalSystem** | Main controller managing all operations |

---

## 🚀 Installation

### Prerequisites
- **Java 8** or higher installed
- Command-line terminal or IDE (IntelliJ, Eclipse, VS Code)

### Setup Steps

1. **Clone or Download** the repository
   ```bash
   git clone https://github.com/yourusername/vehicle-rental-system.git
   cd vehicle-rental-system
   ```

2. **Compile** the Java file
   ```bash
   javac VehicleRentalSystem.java
   ```

3. **Run** the application
   ```bash
   java VehicleRentalSystem
   ```

---

## 💻 Usage

### Main Menu Options

```
═══════════════════════ MAIN MENU ═══════════════════════
1. Add Vehicle
2. View Available Vehicles
3. Rent Vehicle
4. Return Vehicle
5. View Rental History
6. Exit
═══════════════════════════════════════════════════════
```

### Example Workflow

#### Adding a Vehicle
```
Enter Vehicle Type (1. Car | 2. Bike): 1
Enter ID: CAR001
Enter Brand: Honda
Enter Model: City
Enter Rent Per Day (₹): 1500
Enter Number of Seats: 5
✓ Vehicle Added Successfully!
```

#### Renting a Vehicle
```
Enter Customer ID: CUST001
Enter Customer Name: John Doe
Enter Phone Number: 9876543210
Enter Vehicle ID to Rent: CAR001
Enter Number of Days: 3
✓ Vehicle Rented Successfully!

==================== RENTAL SUMMARY ====================
Customer ID: CUST001
Customer Name: John Doe
Phone Number: 9876543210
Vehicle ID: CAR001
Brand: Honda
Model: City
Rent Per Day: ₹1500.00
Availability: Rented
Number of Days: 3
Total Cost: ₹4500.00
=========================================================
```

#### Returning a Vehicle
```
Enter Vehicle ID to Return: CAR001
✓ Vehicle Returned Successfully!
Total Rental Cost: ₹4500.00
```

---

## 📊 Data Flow

```
┌─────────────────────────────────────────┐
│      Start Vehicle Rental System        │
└──────────────┬──────────────────────────┘
               │
       ┌───────▼────────┐
       │   Main Menu    │
       └───┬────┬───┬───┴─┬──┬─────────┘
           │    │   │    │  │
      1    │ 2  │ 3 │4   │5 │ 6
    Add    View Rent Return View Exit
  Vehicle  Avail Veh  Veh  History
    │      │    │    │    │  │
    └──────┴────┴────┴────┴──┘
           │
      Process Action
           │
      Update System
           │
      Return to Menu
```

---

## 🛠️ Technical Details

### Object-Oriented Principles

- **Inheritance**: Vehicle class is extended by Car and Bike
- **Encapsulation**: Private attributes with public getters/setters
- **Polymorphism**: showDetails() method overridden in subclasses
- **Abstraction**: Complex rental logic hidden from user interface

### Input Validation

The system validates:
- ✅ Vehicle type selection
- ✅ Positive rental amounts and days
- ✅ Vehicle availability before rental
- ✅ Vehicle existence before operations

### Cost Calculation

```
Total Rental Cost = Rent Per Day × Number of Days
```

---

## 📝 Code Example

### Creating a Vehicle
```java
// Create a car
Car myCar = new Car("CAR001", "Honda", "City", 1500, 5);

// Create a bike
Bike myBike = new Bike("BIKE001", "Hero", "Splendor", 500, 150);
```

### Creating a Rental
```java
Customer customer = new Customer("CUST001", "John Doe", "9876543210");
Rental rental = new Rental(customer, myCar, 3);
rental.showRentalSummary();
```

---

## 🔄 Future Enhancements

- [ ] Database integration (MySQL/PostgreSQL)
- [ ] Late fee calculation for overdue rentals
- [ ] Customer loyalty discounts
- [ ] Payment gateway integration
- [ ] Email notifications
- [ ] GUI using Swing/JavaFX
- [ ] Advanced search and filtering
- [ ] File-based persistence
- [ ] Admin authentication
- [ ] Multi-branch support

---

## 📋 Requirements

| Component | Version |
|-----------|---------|
| Java | 8+ |
| Operating System | Windows/Mac/Linux |
| Memory | 512 MB minimum |
| Disk Space | 10 MB |

---

## 🤝 Contributing

Contributions are welcome! Here's how you can help:

1. **Fork** the repository
2. **Create** your feature branch (`git checkout -b feature/AmazingFeature`)
3. **Commit** your changes (`git commit -m 'Add some AmazingFeature'`)
4. **Push** to the branch (`git push origin feature/AmazingFeature`)
5. **Open** a Pull Request

### Coding Standards
- Follow Java naming conventions
- Add meaningful comments for complex logic
- Ensure proper error handling
- Test thoroughly before submitting PR

---

## 📄 License

This project is licensed under the **MIT License** - see the [LICENSE](LICENSE) file for details.

---

## 👨‍💻 Author

**Your Name**  
📧 Email: hemlatachelani@gmail.com  
🔗 GitHub: [@hemlatachelani](https://github.com/hemlatachelani)

---

## 🙏 Acknowledgments

- Java community for excellent documentation
- Contributors and testers
- Inspiration from real-world rental systems

---


---

## 📈 Project Stats

```
Language: Java
Total Lines: ~300
Classes: 5
Methods: 20+
Documentation: Complete
Status: Production Ready ✅
```

---

<div align="center">

⭐ **If you find this project helpful, please consider giving it a star!** ⭐


</div>
