
class Patient {

    static int patientCount = 0;
    static int tokenNumber = 100;

    String patientName;
    int token;

    Patient(String name) {
        patientName = name;
        token = tokenNumber++;
        patientCount++;
    }

    void display() {
        System.out.println("Patient Name: " + patientName);
        System.out.println("Token Number: " + token);
    }

    static void showCount() {
        System.out.println(
            "Total Registered Patients: " + patientCount);
    }
}

public class Main {
    public static void main(String[] args) {

        Patient p1 = new Patient("Rahul");
        Patient p2 = new Patient("Priya");
        Patient p3 = new Patient("Kumar");

        p1.display();
        p2.display();
        p3.display();

        Patient.showCount();

        p1 = null;
        p2 = null;
        p3 = null;

        System.out.println(
            "Patient objects are now eligible for garbage collection.");
    }
}
