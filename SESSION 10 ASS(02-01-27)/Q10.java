import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Patient {
    int id;
    String name;
    int age;
    boolean emergency;

    Patient(int id, String name, int age, boolean emergency) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.emergency = emergency;
    }

    int getPriority() {
        if (emergency) {
            return 1;
        } else if (age >= 60) {
            return 2;
        } else {
            return 3;
        }
    }
}

class Appointment {
    Patient patient;
    String type;
    double fee;

    Appointment(Patient patient, String type, double fee) {
        this.patient = patient;
        this.type = type;
        this.fee = fee;
    }

    void display() {
        System.out.println("Patient: " + patient.name);
        System.out.println("Appointment Type: " + type);
        System.out.println("Fee: Rs. " + fee);
        System.out.println("Priority: " + patient.getPriority());
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Patient> patients = new ArrayList<Patient>();

        patients.add(new Patient(101, "Rahul", 25, false));
        patients.add(new Patient(102, "Anitha", 65, false));
        patients.add(new Patient(103, "Kiran", 40, true));

        Collections.sort(patients, new Comparator<Patient>() {
            public int compare(Patient p1, Patient p2) {
                return p1.getPriority() - p2.getPriority();
            }
        });

        System.out.println("COMMUNITY HEALTH CENTRE");
        System.out.println("PATIENT QUEUE");

        for (Patient p : patients) {
            Appointment a = new Appointment(
                p, "Tele-consultation", 300.0
            );

            a.display();
            System.out.println("-------------------");
        }

        double fee = 300.0;
        double subsidy = 50.0;

        System.out.println("Original Fee: Rs. " + fee);
        System.out.println("Subsidy: Rs. " + subsidy);
        System.out.println("Final Amount: Rs. " + (fee - subsidy));
    }
}
