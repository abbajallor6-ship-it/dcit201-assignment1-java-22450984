# DCIT 201 Assignment 1 - Object-Oriented Programming Principles in Java

- **Name:** Atiku Kausar Osman
- **Student ID:** 22450984
- **Repository:** https://github.com/abbajallor6-ship-it/dcit201-assignment1-java-22450984

## How to Run Each Question
- Q1: `cd q1-encapsulation && javac *.java && java WalletTest`
- Q2: `cd q2-inheritance && javac *.java && java VehicleTest`
- Q3: `cd q3-polymorphism && javac *.java && java PayrollTest`
- Q4: `cd q4-abstraction && javac *.java && java NotificationTest`

## Outputs
- Q1: Valid/invalid deposit, wrong PIN, transfer, daily limit, PIN change, invalid phone caught, final balances printed.
- Q2: Trotro (GHS 19.00), Taxi (GHS 48.00), IntercityBus (GHS 55.00), VipBus (GHS 90.00) for 20 km.
- Q3: Dr. Mensah (6500.00), Efua Addo (6387.50), Yaw Osei (4100.00), Intern (1200.00); Total: GHS 18187.50; Bonuses: 650.00 and 975.00.
- Q4: SMS, Email, Push, invalid recipient failure, total cost (GHS 0.15), and scheduled notifications.

## Question Notes
- **Q1 (Encapsulation):** No `setBalance()` or `getPin()` prevents bypassing validation/limits and exposing credentials. Public `balance` allows arbitrary modification and corrupted transaction counts.
- **Q2 (Inheritance):** `Vehicle` -> `Trotro`, `Taxi`, `IntercityBus` -> `VipBus`. Overriding `final` `getRegistrationNumber()` causes a compiler error because `final` methods cannot be overridden.
- **Q3 (Polymorphism):** Overloaded `calculateBonus` is compile-time polymorphism; `calculatePay()` and `getRole()` via `Employee[]` are run-time polymorphism (dynamic dispatch).
- **Q4 (Abstraction):** `new Notification(...)` fails because abstract classes cannot be instantiated. `Notification` is an abstract class (shared state + `send()`), while `Schedulable` is an interface (optional scheduling capability).

## AI Usage Statement
Used an AI assistant to draft structure, explain compiler diagnostics, and verify submission steps; code was tested and reviewed manually.
