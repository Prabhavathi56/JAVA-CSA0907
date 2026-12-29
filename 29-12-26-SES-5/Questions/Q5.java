
class Patient {
    int patientId;
    String patientName;

    // Static variables shared by all objects
    static int patientCount = 0;
    static int tokenNumber = 100;

    Patient(int id, String name) {
        patientId = id;
        patientName = name;

        patientCount++;
        tokenNumber++;
    }

    void displayPatient() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Token Number: " + tokenNumber);
    }

    // Static method
    static void displayCount() {
        System.out.println("Total Patients: " + patientCount);
    }
}

public class Q5 {
    public static void main(String[] args) {

        Patient p1 = new Patient(101, "Arun");
        Patient p2 = new Patient(102, "Priya");
        Patient p3 = new Patient(103, "Ravi");

        System.out.println("PATIENT DETAILS");

        p1.displayPatient();
        System.out.println();

        p2.displayPatient();
        System.out.println();

        p3.displayPatient();
        System.out.println();

        Patient.displayCount();
    }
}
