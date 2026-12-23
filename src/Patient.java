public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0.0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        this.diagnosis = isValidText(diagnosis) ? diagnosis.trim() : "Not assigned";
        this.outstandingBalance = isValidNonNegativeMoney(outstandingBalance) ? outstandingBalance : 0.0;
    }

    private boolean isValidText(String value) {
        return value != null && !value.isBlank();
    }

    private boolean isValidNonNegativeMoney(double amount) {
        return Double.isFinite(amount) && amount >= 0.0;
    }

    private boolean isValidPositiveMoney(double amount) {
        return Double.isFinite(amount) && amount > 0.0;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public boolean setDiagnosis(String diagnosis) {
        if (!isValidText(diagnosis)) {
            return false;
        }
        this.diagnosis = diagnosis.trim();
        return true;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isValidPositiveMoney(amount)) {
            return false;
        }
        double updatedBalance = this.outstandingBalance + amount;
        if (!Double.isFinite(updatedBalance)) {
            return false;
        }
        this.outstandingBalance = updatedBalance;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidPositiveMoney(amount) || amount > this.outstandingBalance) {
            return false;
        }
        this.outstandingBalance -= amount;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println("Patient #" + id + " | Name: " + getName() +
                " | Age: " + getAge() + " | Diagnosis: " + diagnosis +
                " | Balance: " + String.format("%.2f", outstandingBalance));
    }

    @Override
    public String toString() {
        return "Patient{id=" + id +
                ", name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", diagnosis='" + diagnosis + '\'' +
                ", outstandingBalance=" + outstandingBalance +
                '}';
    }
}
