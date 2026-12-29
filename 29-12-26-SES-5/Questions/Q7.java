
class Patient {
    int patientId;
    String patientName;

    Patient(int id, String name) {
        patientId = id;
        patientName = name;
    }

    // Method to calculate priority
    int calculatePriority() {
        return 3;
    }

    // Method overloading
    double calculateFee() {
        return 300.0;
    }

    double calculateFee(double discount) {
        return 300.0 - discount;
    }

    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + patientName);
    }
}

class EmergencyPatient extends Patient {

    EmergencyPatient(int id, String name) {
        super(id, name);
    }

    // Method overriding
    @Override
    int calculatePriority() {
        return 1;
    }

    @Override
    double calculateFee() {
        return 200.0;
    }
}

class SeniorPatient extends Patient {

    SeniorPatient(int id, String name) {
        super(id, name);
    }

    @Override
    int calculatePriority() {
        return 2;
    }
}

public class Q7 {
    public static void main(String[] args) {

        Patient p1 = new Patient(101, "Arun");
        Patient p2 = new EmergencyPatient(102, "Priya");
        Patient p3 = new SeniorPatient(103, "Ravi");

        Patient[] patients = {p1, p2, p3};

        System.out.println("PATIENT PRIORITY DETAILS");

        for (Patient p : patients) {
            p.displayDetails();
            System.out.println("Priority: "
                    + p.calculatePriority());
            System.out.println("Consultation Fee: "
                    + p.calculateFee());
            System.out.println();
        }

        System.out.println("Fee after discount: "
                + p1.calculateFee(50));

        System.out.println("Emergency Patient Fee: "
                + p2.calculateFee());
    }
}
