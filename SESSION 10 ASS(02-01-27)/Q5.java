class Patient {
    static int tokenNumber = 100;
    static int patientCount = 0;

    int token;
    String name;

    Patient(String name) {
        this.name = name;
        token = ++tokenNumber;
        patientCount++;
    }

    void display() {
        System.out.println("Patient Name: " + name);
        System.out.println("Token Number: " + token);
    }

    static void displayCount() {
        System.out.println("Total Patients: " + patientCount);
    }
}

public class Main {
    public static void main(String[] args) {
        Patient p1 = new Patient("Rahul");
        Patient p2 = new Patient("Anitha");
        Patient p3 = new Patient("Kiran");

        p1.display();
        p2.display();
        p3.display();

        Patient.displayCount();
    }
}
