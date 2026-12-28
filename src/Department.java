public class Department {
    private String name;
    private final Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        this.name = isValidText(name) ? name.trim() : "Unknown";
        this.doctors = doctors == null ? new Doctor[0] : doctors.clone();
    }

    public String getName() {
        return name;
    }

    public int getDoctorCount() {
        return doctors.length;
    }

    public boolean setName(String name) {
        if (!isValidText(name)) {
            return false;
        }
        this.name = name.trim();
        return true;
    }

    private static boolean isValidText(String text) {
        return text != null && !text.isBlank();
    }

    public void displayInfo() {
        System.out.println("Department: " + name + " | Doctors: " + doctors.length);
        for (int i = 0; i < doctors.length; i++) {
            System.out.println("  " + (i + 1) + ") " + doctors[i].shortLabel());
            doctors[i].displayInfo();
        }
    }

    @Override
    public String toString() {
        return "Department{name='" + name + "', doctors=" + doctors.length + "}";
    }
}
