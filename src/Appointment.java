public class Appointment {
    private static int appointmentIdGenerator = 100;
    private final int appointmentId;
    private Patient patient;
    private Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.appointmentId = appointmentIdGenerator++;
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public Patient getPatient() {
        return patient;
    }

    public boolean setPatient(Patient patient) {
        if (patient == null) {
            return false;
        }
        this.patient = patient;
        return true;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public boolean setDoctor(Doctor doctor) {
        if (doctor == null) {
            return false;
        }
        this.doctor = doctor;
        return true;
    }

    public void displayAppointment() {
        System.out.println("Appointment #" + appointmentId + " [" + details + "]");
        if (patient != null) {
            System.out.println("  Patient: " + patient.formatSummary() + " | Diagnosis: " + patient.getDiagnosis());
        } else {
            System.out.println("  Patient: None");
        }
        if (doctor != null) {
            System.out.println("  Doctor:  " + doctor.formatSummary() + " | Specialization: " + doctor.getSpecialization());
        } else {
            System.out.println("  Doctor:  None");
        }
    }

    @Override
    public String toString() {
        return "Appointment{appointmentId=" + appointmentId +
                ", patient=" + (patient != null ? patient.getName() : "None") +
                ", doctor=" + (doctor != null ? doctor.getName() + " (" + doctor.getSpecialization() + ")" : "None") +
                ", details={" + details + "}}";
    }
}
