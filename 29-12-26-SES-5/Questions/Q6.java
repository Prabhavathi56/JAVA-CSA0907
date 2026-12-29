
class Patient {
    int patientId;
    String patientName;

    Patient(int id, String name) {
        patientId = id;
        patientName = name;
    }

    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + patientName);
    }
}

// Walk-in patient
class WalkInPatient extends Patient {
    WalkInPatient(int id, String name) {
        super(id, name);
    }

    void displayType() {
        System.out.println("Patient Type: Walk-in Patient");
    }
}

// Appointment patient
class AppointmentPatient extends Patient {
    AppointmentPatient(int id, String name) {
        super(id, name);
    }

    void displayType() {
        System.out.println("Patient Type: Appointment Patient");
    }
}

// Emergency patient
class EmergencyPatient extends Patient {
    EmergencyPatient(int id, String name) {
        super(id, name);
    }

    void displayType() {
        System.out.println("Patient Type: Emergency Patient");
    }
}

public class Q6 {
    public static void main(String[] args) {

        WalkInPatient p1 =
            new WalkInPatient(101, "Arun");

        AppointmentPatient p2 =
            new AppointmentPatient(102, "Priya");

        EmergencyPatient p3 =
            new EmergencyPatient(103, "Ravi");

        System.out.println("COMMUNITY HEALTH CENTRE");
        System.out.println();

        p1.displayDetails();
        p1.displayType();

        System.out.println();

        p2.displayDetails();
        p2.displayType();

        System.out.println();

        p3.displayDetails();
        p3.displayType();
    }
}
