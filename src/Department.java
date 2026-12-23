public class Department {
    private String departmentName;
    private Doctor[] doctors;

    public Department(String departmentName, Doctor[] doctors) {
        this.departmentName = isValidText(departmentName) ? departmentName.trim() : "General Department";
        if (doctors != null) {
            this.doctors = new Doctor[doctors.length];
            for (int i = 0; i < doctors.length; i++) {
                this.doctors[i] = doctors[i];
            }
        } else {
            this.doctors = new Doctor[0];
        }
    }
    private boolean isValidText(String value) {
        return value != null && !value.isBlank();
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public boolean setDepartmentName(String departmentName) {
        if (!isValidText(departmentName)) {
            return false;
        }
        this.departmentName = departmentName.trim();
        return true;
    }

    public Doctor[] getDoctors() {
        Doctor[] copy = new Doctor[doctors.length];
        for (int i = 0; i < doctors.length; i++) {
            copy[i] = doctors[i];
        }
        return copy;
    }
    public void displayDepartmentInfo() {
        System.out.println("=== Department: " + departmentName + " ===");
        if (doctors.length == 0) {
            System.out.println("  No doctors assigned.");
            return;
        }
        for (Doctor doc : doctors) {
            if (doc != null) {
                System.out.println("  - " + doc.formatSummary() + " | Spec: " + doc.getSpecialization());
            }
        }
    }
    @Override
    public String toString() {
        return "Department{departmentName='" + departmentName + "', doctorsCount=" + doctors.length + "}";
    }
}
