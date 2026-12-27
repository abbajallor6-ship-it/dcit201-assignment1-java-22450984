# DCIT 201 Assignment 1 - OOP in Java

- **Name:** Atiku Kausar Osman
- **Student ID:** 22450984
- **GitHub:** https://github.com/abbajallor6-ship-it/dcit201-assignment1-java-22450984

- **Q1:** `cd q1-encapsulation && javac *.java && java WalletTest`
- **Q2:** `cd q2-inheritance && javac *.java && java VehicleTest`
- **Q3:** `cd q3-polymorphism && javac *.java && java PayrollTest`
- **Q4:** `cd q4-abstraction && javac *.java && java NotificationTest`

## Test Outputs
- **Q1:** Tested invalid deposits, wrong PIN, valid withdrawal, transfer between Ama and Kwame, daily limit check, PIN change, and invalid phone number rejection. Final balances and transaction counts printed correctly.
- **Q2:** 20km fares printed as Trotro (GHS 19.00), Taxi (GHS 48.00), IntercityBus (GHS 55.00), and VipBus (GHS 90.00).
- **Q3:** Dr. Mensah (GHS 6500.00), Efua Addo (GHS 6387.50), Yaw Osei (GHS 4100.00), and Intern (GHS 1200.00), giving a total payroll of GHS 18187.50. Bonuses printed as GHS 650.00 (10%) and GHS 975.00 (15%).
- **Q4:** Sent SMS, Email, and Push notifications, caught an invalid email recipient, printed total cost (GHS 0.15), and showed scheduled notifications for 2026-12-28.

## Short Notes
- **Q1 (Encapsulation):** Leaving out `setBalance()` and `getPin()` makes sure nobody can jump straight to changing a wallet balance or reading a user's PIN. If `balance` were public, any code could overwrite it directly without checking the daily limit or updating the transaction count.
- **Q2 (Inheritance):** The hierarchy goes `Vehicle` -> `Trotro`, `Taxi`, and `IntercityBus` -> `VipBus`. Trying to override `getRegistrationNumber()` fails to compile because it is marked `final`, which makes sense since a vehicle's registration number shouldn't be changed once it's registered.
- **Q3 (Polymorphism):** `calculateBonus` is overloaded (decided at compile time based on the parameters), while `calculatePay()` and `getRole()` are overridden and resolved at runtime when looping through the `Employee[]` array.
- **Q4 (Abstraction):** Trying to instantiate `new Notification(...)` directly won't compile since it's abstract. I used an abstract class for `Notification` because the subclasses share state and must implement `send()`, while `Schedulable` is an interface since only some notifications need scheduling.

## AI Usage
I used an AI assistant to help sort out compiler and Git errors in VS Code and double-check my submission steps. I compiled, ran and verified all four programs myself.
