# HospitalManagementSystem

Console application in Java that models a small hospital: people (patients and doctors), departments,
appointments and a menu for working with them. The project demonstrates encapsulation, inheritance,
overriding, an interface, and association / aggregation / composition.

## Project structure

```
HospitalManagementSystem/
├── src/
│   ├── Main.java                 data creation, demonstrations, console menu
│   ├── Person.java               superclass (id, name, age)
│   ├── Patient.java              extends Person, implements Billable
│   ├── Doctor.java               extends Person
│   ├── Billable.java             interface: addCharge, payBill
│   ├── Department.java           aggregation: array of existing Doctor objects
│   ├── Appointment.java          association: existing Patient and Doctor
│   └── AppointmentDetails.java   composition: created and owned by Appointment
├── docs/
│   ├── UML_class_diagram.png     UML class diagram
│   ├── test_input.txt            scripted menu input used for the tests
│   └── test_output.txt           real program output for that input
├── .gitignore
└── README.md
```

## How to run

IntelliJ IDEA: open the folder, mark `src` as Sources Root, run `Main`.

Terminal (JDK 17+):

```
javac -d out src/*.java
java -cp out Main
```

To replay the documented test session: `java -cp out Main < docs/test_input.txt`

## Design summary

| Concept | Where |
|---|---|
| Encapsulation | all fields private (or `protected id`), validated setters return `boolean`, no ID setter, no public balance setter |
| Safe defaults | name `Unknown`, age `0`, diagnosis / specialization `Not assigned`, money `0` |
| Inheritance | `Patient` and `Doctor` call `super(...)`; `Person` is their direct superclass, `Object` the indirect one |
| Access modifiers | `protected id` used in `getPatientCode()` / `getDoctorCode()`; package-private `Doctor.shortLabel()` used by `Appointment` and `Department` |
| Overriding | `displayInfo()` and `toString()` overridden in `Patient` and `Doctor` (`toString()` overrides `Object`) |
| Abstraction | `Person[]` holds patients and doctors; `displayInfo()` is chosen at run time; `Billable` interface is implemented by `Patient` |
| Aggregation | `Department` stores references to existing `Doctor` objects (a doctor can belong to two departments) |
| Association | `Appointment` stores references to an existing `Patient` and `Doctor` |
| Composition | `Appointment` creates its own `private final AppointmentDetails` |

## Menu

1 patients, 2 doctors, 3 departments with doctors, 4 appointments with details, 5 find a person by ID,
6 add a charge, 7 pay a bill, 8 update a doctor's specialization, 0 exit.
Unknown IDs and invalid input print an error and the menu continues.

## Test evidence

Every row was executed; "Actual result" is copied from `docs/test_output.txt`.

| # | Test scenario | Input | Expected result | Actual result | Pass |
|---|---|---|---|---|---|
| 1 | Create patient and doctor objects | 3 patients + 3 doctors created in `Main` | Unique IDs across both subclasses | IDs 1–3 patients, 4–6 doctors (7 and 8 for the validation objects) | yes |
| 2 | Invalid name, age or salary | `new Patient("   ", 150, "", -100)`, `new Doctor(null, -3, " ", NaN)`, `setAge(200)`, `setSalary(-5)` | Safe default or unchanged value | Name `Unknown`, age `0`, diagnosis `Not assigned`, salary `0.0`; setters return `false`, values unchanged | yes |
| 3 | Charge 2000 to balance 5000 | menu 6, ID 1, `2000` | Balance becomes 7000 | `Success: new balance is 7000.0` | yes |
| 4 | Pay 3000 from balance 7000 | menu 7, ID 1, `3000` | Balance becomes 4000 | `Success: new balance is 4000.0` | yes |
| 5 | Pay 5000 from balance 4000 | menu 7, ID 1, `5000` | Rejected, balance unchanged | `Error: payment rejected, balance is still 4000.0` | yes |
| 6 | Zero, negative or nonfinite amount | menu 6: `0`, `-5`, `NaN`; menu 7: `Infinity` | Rejected, balance unchanged | `Error: ... rejected, balance is still 4000.0` four times | yes |
| 7 | Update a doctor's specialization | menu 8, ID 4, `Electrophysiology`; then menu 4 | Appointment displays updated value | `Dr. Arman Kassymov (Electrophysiology)` in appointment 1 | yes |
| 8 | Display department / appointment | menu 3 and menu 4 | Correct linked objects and owned details | Both departments list their doctors; each appointment shows patient, doctor, date, time, room | yes |
| 9 | Unknown ID or invalid menu input | menu 5 ID `99`; menu 6 ID `99`; menu 8 ID `77`; menu `abc`; menu `42` | Error message, menu continues | `Error: no person with ID 99.`, `Error: invalid menu input...`, `Error: unknown menu option 42.`; menu is shown again | yes |
| 10 | Blank specialization | menu 8, ID 4, three spaces | Rejected, value unchanged | `Error: specialization cannot be blank, it is still Electrophysiology` | yes |
| 11 | Select Exit | menu `0` | Application terminates normally | `Goodbye!`, process ends | yes |

## UML

`docs/UML_class_diagram.png` shows all classes and the `Billable` interface with fields, methods, visibility
and multiplicities: inheritance (hollow triangle), interface realization (dashed hollow triangle),
association (open arrow), aggregation (hollow diamond) and composition (filled diamond).
