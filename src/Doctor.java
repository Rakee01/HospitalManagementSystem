public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        this.specialization = "Not assigned";
        this.salary = 0.0;
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        this.specialization = isValidText(specialization) ? specialization.trim() : "Not assigned";
        this.salary = isValidSalary(salary) ? salary : 0.0;
    }

    private boolean isValidText(String value) {
        return value != null && !value.isBlank();
    }
    private boolean isValidSalary(double salary) {
        return Double.isFinite(salary) && salary >= 0.0;
    }
    public String getSpecialization() {
        return specialization;
    }
    public boolean setSpecialization(String specialization) {
        if (!isValidText(specialization)) {
            return false;
        }
        this.specialization = specialization.trim();
        return true;
    }

    public double getSalary() {
        return salary;
    }

    public boolean setSalary(double salary) {
        if (!isValidSalary(salary)) {
            return false;
        }
        this.salary = salary;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println("Doctor #" + id + " | Name: " + getName() +
                " | Age: " + getAge() + " | Specialization: " + specialization +
                " | Salary: " + String.format("%.2f", salary));
    }

    @Override
    public String toString() {
        return "Doctor{id=" + id +
                ", name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", specialization='" + specialization + '\'' +
                ", salary=" + salary +
                '}';
    }
}
