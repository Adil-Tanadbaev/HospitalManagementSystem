public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        this.diagnosis = isValidText(diagnosis) ? diagnosis.trim() : "Not assigned";
        this.outstandingBalance = isValidBalance(outstandingBalance) ? outstandingBalance : 0;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public boolean setDiagnosis(String diagnosis) {
        if (!isValidText(diagnosis)) {
            return false;
        }
        this.diagnosis = diagnosis.trim();
        return true;
    }

    public String getPatientCode() {
        return "P-" + id;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isValidAmount(amount)) {
            return false;
        }
        double newBalance = outstandingBalance + amount;
        if (!Double.isFinite(newBalance)) {
            return false;
        }
        outstandingBalance = newBalance;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidAmount(amount) || amount > outstandingBalance) {
            return false;
        }
        outstandingBalance -= amount;
        return true;
    }

    private static boolean isValidText(String text) {
        return text != null && !text.isBlank();
    }

    private static boolean isValidBalance(double value) {
        return Double.isFinite(value) && value >= 0;
    }

    private static boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("   Patient code: " + getPatientCode() + " | Diagnosis: " + diagnosis
                + " | Outstanding balance: " + outstandingBalance);
    }

    @Override
    public String toString() {
        return "Patient{id=" + id + ", name='" + getName() + "', age=" + getAge()
                + ", diagnosis='" + diagnosis + "', outstandingBalance=" + outstandingBalance + "}";
    }
}
