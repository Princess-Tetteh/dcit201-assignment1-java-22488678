# DCIT 201 – Programming I Assignment 1

**Name:** Princess Akua Tetteh  
**Student ID:** 22488678  
**GitHub Repository:** https://github.com/Princess-Tetteh/dcit201-assignment1-java-22488678

## Introduction

This repository contains my solutions to the four questions in DCIT 201 Programming I Assignment 1. The assignment demonstrates the four main principles of Object-Oriented Programming (OOP): Encapsulation, Inheritance, Polymorphism and Abstraction.

All programs were written in Java and tested using JDK 21.

## Project Structure

```text
dcit201-assignment1-java-22488678/
│
├── .gitignore
├── README.md
│
├── q1-encapsulation/
│   ├── MoMoWallet.java
│   └── WalletTest.java
│
├── q2-inheritance/
│   ├── Vehicle.java
│   ├── Trotro.java
│   ├── Taxi.java
│   ├── IntercityBus.java
│   ├── VipBus.java
│   └── VehicleTest.java
│
├── q3-polymorphism/
│   ├── Employee.java
│   ├── HourlyEmployee.java
│   ├── CommissionEmployee.java
│   ├── Intern.java
│   ├── Payroll.java
│   └── PayrollTest.java
│
└── q4-abstraction/
    ├── Notification.java
    ├── Schedulable.java
    ├── SmsNotification.java
    ├── EmailNotification.java
    ├── PushNotification.java
    ├── NotificationService.java
    └── NotificationTest.java
```

## How to Compile and Run

Each question is independent and can be compiled and executed separately from the main project folder.

### Question 1 – Encapsulation

```bash
javac q1-encapsulation/*.java
java -cp q1-encapsulation WalletTest
```

**Output:**

```text
VALID DEPOSIT: true
INVALID DEPOSIT: false
WRONG PIN WITHDRAWAL: false
SUCCESSFUL WITHDRAWAL: true
SUCCESSFUL TRANSFER: true
WITHDRAWAL ABOVE BALANCE: false
DAILY LIMIT TEST: false
CHANGE PIN: true
INVALID PHONE CAUGHT: Invalid phone number format. It should start with '0' followed by 9 digits.

FINAL WALLETS:
Ama Mensah (024****567): GHS 2500.00
Kojo Asante (020****567): GHS 1000.00
```

### Question 2 – Inheritance

```bash
javac q2-inheritance/*.java
java -cp q2-inheritance VehicleTest
```

**Output:**

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Circle to Madina
Fare for 20 km: GHS 21.00
----------------------------
Reg: GR-5678-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 45.60
----------------------------
Reg: GR-9876-24 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 45.00
----------------------------
Reg: GR-1111-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 82.50
----------------------------
```

### Question 3 – Polymorphism

```bash
javac q3-polymorphism/*.java
java -cp q3-polymorphism PayrollTest
```

**Output:**

```text
EMPLOYEE PAYROLL
============================
Name: Ama Mensah | Staff ID: EMP001 | Role: Salaried Employee | Monthly Pay: GHS 3000.00
Ama Mensah receives a fixed monthly amount.
----------------------------
Name: Kojo Asante | Staff ID: EMP002 | Role: Hourly Employee | Monthly Pay: GHS 3800.00
Kojo Asante worked 180.0 hours.
----------------------------
Name: Abena Owusu | Staff ID: EMP003 | Role: Commission Employee | Monthly Pay: GHS 3000.00
Abena Owusu made sales worth GHS 10000.00.
----------------------------
Name: Yaw Boateng | Staff ID: EMP004 | Role: Intern | Monthly Pay: GHS 1200.00
Yaw Boateng receives a fixed monthly amount.
----------------------------
TOTAL PAYROLL: GHS 11000.00

BONUS CALCULATIONS
============================
Ama's default 10% bonus: GHS 300.00
Kojo's 15% bonus: GHS 570.00
```

### Question 4 – Abstraction

```bash
javac q4-abstraction/*.java
java -cp q4-abstraction NotificationTest
```

**Output:**

```text
NOTIFICATION RESULTS
============================
SENT via SMS to 0241234567 | Message: Your mobile money transaction ... | Cost: GHS 0.05
SENT via SMS to 0201234567 | Message: This is a very long SMS messag... | Cost: GHS 0.10
SENT via Email to ama@example.com | Message: Your account has been successf... | Cost: GHS 0.00
FAILED: Invalid recipient for Email
SENT via Push Notification to tok_123456789 | Message: You have received a new notifi... | Cost: GHS 0.00
FAILED: Invalid recipient for SMS
----------------------------
TOTAL NOTIFICATION COST: GHS 0.15

SCHEDULED NOTIFICATIONS
============================
SMS scheduled for 2026-12-28 09:00 to 0241234567
SMS scheduled for 2026-12-28 09:00 to 0201234567
Email scheduled for 2026-12-28 09:00 to ama@example.com
```

---

## Questions and Answers

### Question 1 – Encapsulation

**1. Why did I not provide a setBalance() method?**

I did not provide a `setBalance()` method because the wallet balance should not be changed directly. Instead, the balance is updated through methods such as `deposit()`, `withdraw()` and `transfer()`. These methods check whether a transaction is valid before changing the balance.

**2. Why is there no getPin() method?**

There is no `getPin()` method because the PIN is confidential information. Allowing other classes to retrieve it could expose the user's security details.

**3. What could go wrong if balance was public?**

If the balance was public, other classes could change it directly without following the wallet's rules. For example, someone could assign a negative balance or increase the balance without making a deposit. Keeping it private protects the wallet's data.

### Question 2 – Inheritance

**1