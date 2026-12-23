# Hospital Management System

Console-based Java application demonstrating Object-Oriented Programming principles: encapsulation, inheritance, polymorphism, interfaces, and object relationships (association, aggregation, and composition).

## Project Structure
- `Person.java` — Base class with auto-incremented unique ID, validation, and package-private helper.
- `Billable.java` — Interface defining `addCharge` and `payBill` operations.
- `Patient.java` — Subclass of `Person` implementing `Billable` with encapsulated balance management.
- `Doctor.java` — Subclass of `Person` storing specialization and salary.
- `Department.java` — Demonstrates **aggregation** (`Department` has `Doctor[]`, doctors exist independently).
- `AppointmentDetails.java` — Part of **composition** owned by `Appointment`.
- `Appointment.java` — Demonstrates **association** (`Patient`, `Doctor`) and **composition** (`private final AppointmentDetails`).
- `Main.java` — Entry point with object initialization, polymorphic `Person[]` demonstration, and interactive console menu.
- `docs/` — Contains the UML class diagram.

## How to Run
1. Open the `HospitalManagementSystem` project in IntelliJ IDEA .
2. Run `Main.java`.
3. Follow the on-screen console menu options (`0`–`8`).

## Test Scenarios & Results

| Test Scenario | Input | Expected Result | Actual Result |
| :--- | :--- | :--- | :--- |
| Create patient and doctor objects | `new Patient(...)`, `new Doctor(...)` | Unique IDs across both subclasses (`1, 2, 3, 4, 5, 6`) | Passed: Each object received a sequential unique ID |
| Invalid name, age or salary | `name = "  "`, `age = -5`, `salary = -100` | Safe constructor default (`Unknown`, `0`, `0.0`) or unchanged existing value | Passed: Defaults applied in constructors; setters returned `false` and kept old values |
| Charge 2000 to balance 5000 | Menu `6` -> ID `1`, Amount `2000` | Balance becomes `7000.00` | Passed: Balance updated to `7000.00` |
| Pay 3000 from balance 7000 | Menu `7` -> ID `1`, Amount `3000` | Balance becomes `4000.00` | Passed: Balance updated to `4000.00` |
| Pay 5000 from balance 4000 | Menu `7` -> ID `1`, Amount `5000` | Rejected; balance unchanged (`4000.00`) | Passed: Error displayed, balance remained `4000.00` |
| Zero, negative or nonfinite amount | Menu `6` or `7` -> Amount `0` or `-50` | Rejected; balance unchanged | Passed: Error displayed, balance unchanged |
| Update a doctor specialization | Menu `8` -> ID `4`, Spec `"Interventional Cardiology"` | Appointment displays updated value | Passed: Option `4` showed updated specialization on the linked appointment |
| Display department / appointment | Menu `3` and Menu `4` | Correct linked objects and owned details | Passed: Displayed departments with doctors and appointments with details |
| Unknown ID or invalid menu input | Menu `99` or `"abc"`, ID `999` | Error message; menu continues without crashing | Passed: Clear error printed, loop continued cleanly |
| Select Exit | Menu `0` | Application terminates normally | Passed: Program exited with code 0 |
