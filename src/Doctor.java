public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        this.specialization = "Not assigned";
        this.salary = 0;
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        this.specialization = isValidText(specialization) ? specialization.trim() : "Not assigned";
        this.salary = isValidSalary(salary) ? salary : 0;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getSalary() {
        return salary;
    }

    public boolean setSpecialization(String specialization) {
        if (!isValidText(specialization)) {
            return false;
        }
        this.specialization = specialization.trim();
        return true;
    }

    public boolean setSalary(double salary) {
        if (!isValidSalary(salary)) {
            return false;
        }
        this.salary = salary;
        return true;
    }

    public String getDoctorCode() {
        return "D-" + id;
    }

    String shortLabel() {
        return "Dr. " + getName() + " (" + specialization + ")";
    }

    private static boolean isValidText(String text) {
        return text != null && !text.isBlank();
    }

    private static boolean isValidSalary(double value) {
        return Double.isFinite(value) && value >= 0;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("   Doctor code: " + getDoctorCode() + " | Specialization: " + specialization
                + " | Salary: " + salary);
    }

    @Override
    public String toString() {
        return "Doctor{id=" + id + ", name='" + getName() + "', age=" + getAge()
                + ", specialization='" + specialization + "', salary=" + salary + "}";
    }
}
