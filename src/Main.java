import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Patient p1 = new Patient();
        p1.setName("Amina Kairatova");
        p1.setAge(24);
        p1.setDiagnosis("Seasonal Allergy");
        p1.addCharge(5000.0);

        Patient p2 = new Patient("Daniyar Serikov", 35, "Hypertension", 12500.0);
        Patient p3 = new Patient("Madina Alimova", 19, "Sprained Ankle", 3000.0);

        Doctor d1 = new Doctor();
        d1.setName("Dr. Zhandarbek Zhamaliev");
        d1.setAge(45);
        d1.setSpecialization("Cardiology");
        d1.setSalary(650000.0);

        Doctor d2 = new Doctor("Dr. Rakhmetolla Zhaqyp", 31, "Therapist", 520000.0);
        Doctor d3 = new Doctor("Dr. Zhaqyp Kaliaskarov", 62, "Traumatology", 700000.0);

        Patient[] patients = {p1, p2, p3};
        Doctor[] doctors = {d1, d2, d3};
        Person[] allPeople = {p1, p2, p3, d1, d2, d3};

        Department cardiologyDept = new Department("Cardiology & Therapy", new Doctor[]{d1, d2});
        Department surgeryDept = new Department("Traumatology & Orthopedics", new Doctor[]{d3});
        Department[] departments = {cardiologyDept, surgeryDept};

        Appointment app1 = new Appointment(p2, d1, "2026-12-25", "10:00", "Room 101");
        Appointment app2 = new Appointment(p1, d2, "2026-12-25", "11:30", "Room 104");
        Appointment app3 = new Appointment(p3, d3, "2026-12-26", "14:00", "Room 202");
        Appointment[] appointments = {app1, app2, app3};

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt(scanner, "Select an option: ");

            switch (choice) {
                case 1:
                    System.out.println("\n--- All Patients ---");
                    for (Patient p : patients) {
                        p.displayInfo();
                    }
                    break;

                case 2:
                    System.out.println("\n--- All Doctors ---");
                    for (Doctor d : doctors) {
                        d.displayInfo();
                    }
                    break;

                case 3:
                    System.out.println("\n--- Departments and Their Doctors ---");
                    for (Department dept : departments) {
                        dept.displayDepartmentInfo();
                    }
                    break;

                case 4:
                    System.out.println("\n--- Appointments and Details ---");
                    for (Appointment app : appointments) {
                        app.displayAppointment();
                    }
                    break;

                case 5:
                    int searchId = readInt(scanner, "Enter Person ID to find: ");
                    Person found = findPersonById(allPeople, searchId);
                    if (found != null) {
                        System.out.print("Found: ");
                        found.displayInfo();
                    } else {
                        System.out.println("Error: No person found with ID " + searchId + ".");
                    }
                    break;

                case 6:
                    int chargePatientId = readInt(scanner, "Enter Patient ID to add charge: ");
                    Patient patientToCharge = findPatientById(patients, chargePatientId);
                    if (patientToCharge == null) {
                        System.out.println("Error: Patient with ID " + chargePatientId + " not found.");
                    } else {
                        double chargeAmount = readDouble(scanner, "Enter charge amount: ");
                        if (patientToCharge.addCharge(chargeAmount)) {
                            System.out.println("Success! New balance for " + patientToCharge.getName() +
                                    ": " + String.format("%.2f", patientToCharge.getOutstandingBalance()));
                        } else {
                            System.out.println("Error: Invalid charge amount. Balance remains " +
                                    String.format("%.2f", patientToCharge.getOutstandingBalance()));
                        }
                    }
                    break;

                case 7:
                    int payPatientId = readInt(scanner, "Enter Patient ID to pay bill: ");
                    Patient patientToPay = findPatientById(patients, payPatientId);
                    if (patientToPay == null) {
                        System.out.println("Error: Patient with ID " + payPatientId + " not found.");
                    } else {
                        double payAmount = readDouble(scanner, "Enter payment amount: ");
                        if (patientToPay.payBill(payAmount)) {
                            System.out.println("Success! Remaining balance for " + patientToPay.getName() +
                                    ": " + String.format("%.2f", patientToPay.getOutstandingBalance()));
                        } else {
                            System.out.println("Error: Payment rejected (must be > 0 and <= current balance of " +
                                    String.format("%.2f", patientToPay.getOutstandingBalance()) + ").");
                        }
                    }
                    break;

                case 8:
                    int docId = readInt(scanner, "Enter Doctor ID to update specialization: ");
                    Doctor docToUpdate = findDoctorById(doctors, docId);
                    if (docToUpdate == null) {
                        System.out.println("Error: Doctor with ID " + docId + " not found.");
                    } else {
                        System.out.print("Enter new specialization: ");
                        String newSpec = scanner.nextLine();
                        if (docToUpdate.setSpecialization(newSpec)) {
                            System.out.println("Success! Specialization updated to '" + docToUpdate.getSpecialization() + "'.");
                            for (Appointment app : appointments) {
                                if (app.getDoctor() != null && app.getDoctor().getId() == docToUpdate.getId()) {
                                    app.displayAppointment();
                                }
                            }
                        } else {
                            System.out.println("Error: Specialization cannot be blank. Previous value kept.");
                        }
                    }
                    break;

                case 0:
                    running = false;
                    System.out.println("Exiting Hospital Management System. Goodbye!");
                    break;

                default:
                    System.out.println("Error: Invalid menu option. Please choose between 0 and 8.");
                    break;
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n================ HOSPITAL MENU ================");
        System.out.println("1 — Display all patients");
        System.out.println("2 — Display all doctors");
        System.out.println("3 — Display departments and their doctors");
        System.out.println("4 — Display appointments and their details");
        System.out.println("5 — Find a person by ID");
        System.out.println("6 — Add a patient charge");
        System.out.println("7 — Pay a patient bill");
        System.out.println("8 — Update a doctor's specialization");
        System.out.println("0 — Exit");
        System.out.println("===============================================");
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } else {
                System.out.println("Error: Invalid input. Please enter a whole number.");
                scanner.nextLine();
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            } else {
                System.out.println("Error: Invalid input. Please enter a numeric amount.");
                scanner.nextLine();
            }
        }
    }

    private static Person findPersonById(Person[] people, int id) {
        for (Person p : people) {
            if (p != null && p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private static Patient findPatientById(Patient[] patients, int id) {
        for (Patient p : patients) {
            if (p != null && p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private static Doctor findDoctorById(Doctor[] doctors, int id) {
        for (Doctor d : doctors) {
            if (d != null && d.getId() == id) {
                return d;
            }
        }
        return null;
    }
}
