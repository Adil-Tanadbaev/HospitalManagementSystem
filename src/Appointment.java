import java.util.Objects;

public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.patient = Objects.requireNonNull(patient, "patient must exist");
        this.doctor = Objects.requireNonNull(doctor, "doctor must exist");
        this.details = new AppointmentDetails(date, time, room);
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public AppointmentDetails getDetails() {
        return details;
    }

    public void displayInfo() {
        System.out.println("Appointment: " + patient.getName() + " -> " + doctor.shortLabel());
        patient.displayInfo();
        doctor.displayInfo();
        details.displayInfo();
    }

    @Override
    public String toString() {
        return "Appointment{patient=" + patient.getName() + ", doctor=" + doctor.getName()
                + ", details=" + details + "}";
    }
}
