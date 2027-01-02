import java.util.*;

class Patient {

    String id, name;
    int age;
    boolean emergency, subsidy;

    Patient(String id, String name, int age,
            boolean emergency, boolean subsidy) {

        this.id = id;
        this.name = name;
        this.age = age;
        this.emergency = emergency;
        this.subsidy = subsidy;
    }

    int priority() {
        if (emergency) return 3;
        if (age >= 60) return 2;
        return 1;
    }
}

class Doctor {

    String name;
    double fee;

    Doctor(String name, double fee) {
        this.name = name;
        this.fee = fee;
    }
}

class HealthCentre {

    ArrayList<Patient> patients = new ArrayList<>();

    void register(Patient p) {
        patients.add(p);
        System.out.println("Registered: " + p.name);
    }

    void appointment(Patient p, Doctor d, String type) {

        System.out.println("Appointment Confirmed");
        System.out.println("Patient: " + p.name);
        System.out.println("Doctor: " + d.name);
        System.out.println("Appointment Type: " + type);
    }

    void generateBill(Patient p, Doctor d) {

        double amount = d.fee;

        if (p.subsidy) {
            amount = amount * 0.5;
        }

        System.out.println("Patient: " + p.name);
        System.out.println("Final Bill: Rs. " + amount);
    }

    void showPriority() {

        patients.sort(
            (p1, p2) ->
            Integer.compare(p2.priority(), p1.priority())
        );

        System.out.println("\nPatient Queue:");

        for (Patient p : patients) {
            System.out.println(
                p.name + " Priority: " + p.priority()
            );
        }
    }
}

public class Main {

    public static void main(String[] args) {

        HealthCentre centre = new HealthCentre();

        Doctor d = new Doctor("Dr. Kumar", 400);

        Patient p1 =
            new Patient("P101", "Anu", 65, false, true);

        Patient p2 =
            new Patient("P102", "Ravi", 35, true, false);

        Patient p3 =
            new Patient("P103", "Meena", 28, false, false);

        centre.register(p1);
        centre.register(p2);
        centre.register(p3);

        centre.appointment(
            p1, d, "Tele-Consultation"
        );

        centre.generateBill(p1, d);

        centre.showPriority();

        System.out.println(
            "\nTotal Registered Patients: " +
            centre.patients.size()
        );
    }
}
