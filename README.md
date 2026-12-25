# DCIT 201 - Assignment 1 (Java OOP)

**Name:** Paul Arthur  
**Student ID:** 22459421

**Repository:** [https://github.com/arturodepablo/dcit201-assignment1-java-22459421](https://github.com/arturodepablo/dcit201-assignment1-java-22459421)

## Modules
- `q1-encapsulation/` - Encapsulation (`WalletTest`)
- `q2-inheritance/` - Inheritance (`VehicleTest`)
- `q3-polymorphism/` - Polymorphism (`PaymentTest`)
- `q4-abstraction/` - Abstraction (`BillingTest`)

## How to Run
Open any folder in the terminal and run:

```cmd
javac *.java
java <TestClassName>
```

### Q1 — Encapsulation (`WalletTest`)
```text
Deposit 1000: true
Withdraw 300 (wrong PIN): false
Withdraw 300 (right PIN): true
Transfer 250 to Ama: false
Over-limit withdraw 100: true
Change PIN: true
Wallet[W-001 | Paul Arthur | 0244123456 | Balance: GHS 600.00 | Used Today: GHS 400.00 / 500.00]
Wallet[W-002 | Ama Mensah | 0559876543 | Balance: GHS 0.00 | Used Today: GHS 0.00 / 500.00]
```

### Q2 — Inheritance (`VehicleTest`)
```text
Trotro [GR-1024-22 | Cap: 15 | Base: GHS 5.00] | Route: Circle - Madina | Reg: GR-1024-22 | Fare (20 km): GHS 21.00
Taxi [GW-4410-21 | Cap: 4 | Base: GHS 15.00] | Reg: GW-4410-21 | Fare (20 km): GHS 105.00
IntercityBus [GT-8821-23 | Cap: 45 | Base: GHS 40.00] | Reg: GT-8821-23 | Fare (20 km): GHS 52.00
VipBus [GE-9001-24 | Cap: 36 | Base: GHS 65.00] | Reg: GE-9001-24 | Fare (20 km): GHS 92.00
```

### Q3 — Polymorphism (`PaymentTest`)
```text
MoMo (MTN - 0240000000) [TX-101] -> Default: 252.50 | Explicit: 252.50
Card (****4821) [TX-102] -> Default: 257.25 | Explicit: 257.25
Cash [TX-103] -> Default: 250.00 | Explicit: 250.00
```

### Q4 — Abstraction (`BillingTest`)
```text
ECG Electricity | Account: ECG-22459421 | Units: 120.0 | Bill: GHS 234.00 | Paid: GHS 234.00 | Balance: GHS 0.00
Ghana Water | Account: GW-22459421 | Units: 18.5 | Bill: GHS 82.70 | Paid: GHS 82.70 | Balance: GHS 0.00
```

## Answers

### Q1 — Encapsulation
There is no `setBalance()` so nobody can change the money in the wallet without going through `deposit()`, `withdraw()`, or `transfer()`, which check the rules and daily limit. 
There is no `getPin()` so the secret PIN cannot be read from outside the class.
If `balance` were `public`, anyone could set it to any number (even a negative number) and skip all checks and transaction counts.

### Q2 — Inheritance
```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```
When I try to override `getRegistrationNumber()` in `Taxi`, the compiler gives an error because that method is marked `final` in `Vehicle`. A `final` method cannot be changed by subclasses, so a vehicle's registration number stays safe and consistent.

### Q3 — Polymorphism
- **Compile-time polymorphism (overloading):** Methods with the same name but different parameters. Java picks the right one while compiling.
- **Run-time polymorphism (overriding):** Subclasses replace a parent method with their own version. Even when objects are stored in a parent array, Java checks the real object type while the program is running and calls that object's own method.

### Q4 — Abstraction
When I try `new Notification(...)`, the compiler gives an error because `Notification` is an `abstract` class and cannot be created directly as an object. `Notification` is an abstract class because all notifications share common data (`recipient`, `message`) and shared code (`send()`). `Schedulable` is an interface because scheduling is an extra ability that only some classes need.

## AI Usage Statement
I used an AI tool to help explain OOP concepts, format my `README.md`, and troubleshoot Git commands and errors. I compiled, ran, and tested the Java programs myself.