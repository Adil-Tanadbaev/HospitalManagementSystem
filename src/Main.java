import java.util.Locale;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Patient[] patients;
    static Doctor[] doctors;
    static Department[] departments;
    static Appointment[] appointments;
    static Person[] people;

    static void createData() {
        Patient patient1 = new Patient("Aigerim Nurlanova", 29, "Flu", 5000);
        Patient patient2 = new Patient("Dias Serikov", 45, "Hypertension", 12000);
        Patient patient3 = new Patient();
        patient3.setName("Madina Abenova");
        patient3.setAge(17);
        patient3.setDiagnosis("Fractured wrist");
        patient3.addCharge(3500);

        Doctor doctor1 = new Doctor("Arman Kassymov", 41, "Cardiology", 650000);
        Doctor doctor2 = new Doctor("Laura Bekova", 36, "Neurology", 720000);
        Doctor doctor3 = new Doctor();
        doctor3.setName("Timur Zhaksylykov");
        doctor3.setAge(52);
        doctor3.setSpecialization("Orthopedics");
        doctor3.setSalary(800000);

        patients = new Patient[]{patient1, patient2, patient3};
        doctors = new Doctor[]{doctor1, doctor2, doctor3};
        departments = new Department[]{
                new Department("Heart Center", new Doctor[]{doctor1, doctor2}),
                new Department("Surgery", new Doctor[]{doctor3, doctor1})
        };
        appointments = new Appointment[]{
                new Appointment(patient1, doctor1, "2026-12-10", "09:30", "Room 101"),
                new Appointment(patient2, doctor2, "2026-12-11", "11:00", "Room 204"),
                new Appointment(patient3, doctor3, "2026-12-12", "14:15", "Room 310")
        };
        people = new Person[]{patient1, patient2, patient3, doctor1, doctor2, doctor3};
    }

    static void explainInheritance() {
        System.out.println("=== Inheritance and access modifiers ===");
        Patient patient = patients[0];
        Doctor doctor = doctors[0];
        System.out.println("Direct superclass of Patient: " + patient.getClass().getSuperclass().getSimpleName());
        System.out.println("Direct superclass of Doctor: " + doctor.getClass().getSuperclass().getSimpleName());
        System.out.println("Indirect superclass of both: "
                + patient.getClass().getSuperclass().getSuperclass().getSimpleName());
        System.out.println("Protected id used in subclass methods: " + patient.getPatientCode() + ", "
                + doctor.getDoctorCode());
        System.out.println("Private fields read through getters: " + patient.getName() + ", " + patient.getAge());
        System.out.println("Package-private helper called from Appointment and Department: " + doctor.shortLabel());
        System.out.println("Overridden Object.toString(): " + patient);
        System.out.println();
    }

    static void demonstrateAbstraction() {
        System.out.println("=== Abstraction: Person array and Billable interface ===");
        for (int i = 0; i < people.length; i++) {
            people[i].displayInfo();
        }
        Billable account = patients[0];
        System.out.println("Billable reference, charge 100: " + account.addCharge(100));
        System.out.println("Billable reference, pay 100: " + account.payBill(100));
        System.out.println();
    }

    static void demonstrateValidation() {
        System.out.println("=== Validation ===");
        Patient badPatient = new Patient("   ", 150, "", -100);
        Doctor badDoctor = new Doctor(null, -3, " ", Double.NaN);
        badPatient.displayInfo();
        badDoctor.displayInfo();
        System.out.println("Unique ids: " + badPatient.getId() + " and " + badDoctor.getId());
        System.out.println("setAge(200) accepted: " + badDoctor.setAge(200) + ", age stays " + badDoctor.getAge());
        System.out.println("setSalary(-5) accepted: " + badDoctor.setSalary(-5) + ", salary stays " + badDoctor.getSalary());

        Patient billPatient = new Patient("Bill Test", 30, "Checkup", 5000);
        System.out.println("Charge 2000 to 5000: " + billPatient.addCharge(2000) + ", balance " + billPatient.getOutstandingBalance());
        System.out.println("Pay 3000 from 7000: " + billPatient.payBill(3000) + ", balance " + billPatient.getOutstandingBalance());
        System.out.println("Pay 5000 from 4000: " + billPatient.payBill(5000) + ", balance " + billPatient.getOutstandingBalance());
        System.out.println("Charge 0: " + billPatient.addCharge(0) + ", charge -10: " + billPatient.addCharge(-10)
                + ", charge NaN: " + billPatient.addCharge(Double.NaN) + ", pay Infinity: " + billPatient.payBill(Double.POSITIVE_INFINITY)
                + ", balance " + billPatient.getOutstandingBalance());
        System.out.println("Charge that overflows to Infinity: " + billPatient.addCharge(Double.MAX_VALUE)
                + ", " + billPatient.addCharge(Double.MAX_VALUE) + ", balance finite: "
                + Double.isFinite(billPatient.getOutstandingBalance()));
        System.out.println();
    }

    static void demonstrateRelationships() {
        System.out.println("=== Relationships: specialization change is visible in the appointment ===");
        Appointment appointment = appointments[0];
        System.out.println("Before: " + appointment.getDoctor().getSpecialization());
        doctors[0].setSpecialization("Interventional Cardiology");
        System.out.println("After:  " + appointment.getDoctor().getSpecialization());
        appointment.displayInfo();
        System.out.println();
    }

    static int readInt(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) {
            sc.nextLine();
            System.out.print("Error: enter a whole number: ");
        }
        int value = sc.nextInt();
        sc.nextLine();
        return value;
    }

    static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextDouble()) {
            sc.nextLine();
            System.out.print("Error: enter a number: ");
        }
        double value = sc.nextDouble();
        sc.nextLine();
        return value;
    }

    static String readText(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }

    static Person findPerson(int id) {
        for (int i = 0; i < people.length; i++) {
            if (people[i].getId() == id) {
                return people[i];
            }
        }
        return null;
    }

    static Patient findPatient(int id) {
        for (int i = 0; i < patients.length; i++) {
            if (patients[i].getId() == id) {
                return patients[i];
            }
        }
        return null;
    }

    static Doctor findDoctor(int id) {
        for (int i = 0; i < doctors.length; i++) {
            if (doctors[i].getId() == id) {
                return doctors[i];
            }
        }
        return null;
    }

    static void showPatients() {
        for (int i = 0; i < patients.length; i++) {
            patients[i].displayInfo();
        }
    }

    static void showDoctors() {
        for (int i = 0; i < doctors.length; i++) {
            doctors[i].displayInfo();
        }
    }

    static void showDepartments() {
        for (int i = 0; i < departments.length; i++) {
            departments[i].displayInfo();
        }
    }

    static void showAppointments() {
        for (int i = 0; i < appointments.length; i++) {
            appointments[i].displayInfo();
        }
    }

    static void findPersonById() {
        int id = readInt("Enter person ID: ");
        Person person = findPerson(id);
        if (person == null) {
            System.out.println("Error: no person with ID " + id + ".");
            return;
        }
        person.displayInfo();
    }

    static void addPatientCharge() {
        int id = readInt("Enter patient ID: ");
        Patient patient = findPatient(id);
        if (patient == null) {
            System.out.println("Error: no patient with ID " + id + ".");
            return;
        }
        double amount = readDouble("Enter charge amount: ");
        if (patient.addCharge(amount)) {
            System.out.println("Success: new balance is " + patient.getOutstandingBalance());
        } else {
            System.out.println("Error: charge rejected, balance is still " + patient.getOutstandingBalance());
        }
    }

    static void payPatientBill() {
        int id = readInt("Enter patient ID: ");
        Patient patient = findPatient(id);
        if (patient == null) {
            System.out.println("Error: no patient with ID " + id + ".");
            return;
        }
        double amount = readDouble("Enter payment amount: ");
        if (patient.payBill(amount)) {
            System.out.println("Success: new balance is " + patient.getOutstandingBalance());
        } else {
            System.out.println("Error: payment rejected, balance is still " + patient.getOutstandingBalance());
        }
    }

    static void updateDoctorSpecialization() {
        int id = readInt("Enter doctor ID: ");
        Doctor doctor = findDoctor(id);
        if (doctor == null) {
            System.out.println("Error: no doctor with ID " + id + ".");
            return;
        }
        String specialization = readText("Enter new specialization: ");
        if (doctor.setSpecialization(specialization)) {
            System.out.println("Success: " + doctor.shortLabel());
        } else {
            System.out.println("Error: specialization cannot be blank, it is still " + doctor.getSpecialization());
        }
    }

    static void printMenu() {
        System.out.println();
        System.out.println("===== Hospital Management System =====");
        System.out.println("1 - Display all patients");
        System.out.println("2 - Display all doctors");
        System.out.println("3 - Display departments and their doctors");
        System.out.println("4 - Display appointments and their details");
        System.out.println("5 - Find a person by ID");
        System.out.println("6 - Add a patient charge");
        System.out.println("7 - Pay a patient bill");
        System.out.println("8 - Update a doctor's specialization");
        System.out.println("0 - Exit");
        System.out.print("Choose an option: ");
    }

    static void runMenu() {
        int choice = -1;
        while (choice != 0) {
            printMenu();
            if (!sc.hasNext()) {
                break;
            }
            if (!sc.hasNextInt()) {
                sc.nextLine();
                System.out.println("Error: invalid menu input, enter a number from 0 to 8.");
                continue;
            }
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1 -> showPatients();
                case 2 -> showDoctors();
                case 3 -> showDepartments();
                case 4 -> showAppointments();
                case 5 -> findPersonById();
                case 6 -> addPatientCharge();
                case 7 -> payPatientBill();
                case 8 -> updateDoctorSpecialization();
                case 0 -> System.out.println("Goodbye!");
                default -> System.out.println("Error: unknown menu option " + choice + ".");
            }
        }
    }

    public static void main(String[] args) {
        sc.useLocale(Locale.US);
        createData();
        explainInheritance();
        demonstrateAbstraction();
        demonstrateValidation();
        demonstrateRelationships();
        runMenu();
    }
}
