
import java.util.Scanner;

class Patient {
    String id;
    String name;
    int age;
    boolean emergency;
    boolean senior;

    Patient(String id, String name, int age,
            boolean emergency, boolean senior) {

        this.id = id;
        this.name = name;
        this.age = age;
        this.emergency = emergency;
        this.senior = senior;
    }
}

class Appointment {
    String type;
    boolean booked;

    Appointment(String type) {
        this.type = type;
        booked = false;
    }

    void book() {
        if (!booked) {
            booked = true;
            System.out.println(
                type + " Appointment Confirmed");
        } else {
            System.out.println("Slot Not Available");
        }
    }
}

class QueueManager {

    void selectPatient(Patient p) {

        System.out.println("\nQueue Selection:");

        if (p.emergency) {
            System.out.println("Highest Priority");
        } else if (p.senior) {
            System.out.println("Senior Citizen Priority");
        } else {
            System.out.println("Normal Priority");
        }

        System.out.println(
            "Selected Patient: " + p.name);
    }
}

class Bill {

    double fee;

    Bill(double fee) {
        this.fee = fee;
    }

    double calculate(boolean subsidyEligible) {

        if (subsidyEligible) {
            return fee * 0.80;
        }

        return fee;
    }

    void display(boolean subsidyEligible) {

        System.out.println("\nBill Details:");
        System.out.println("Original Fee: Rs." + fee);

        if (subsidyEligible) {
            System.out.println("Subsidy: 20%");
        }

        System.out.println(
            "Final Amount: Rs." +
            calculate(subsidyEligible));
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println(
            "COMMUNITY HEALTH CENTRE SYSTEM");

        System.out.print("Enter Patient ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        if (id.trim().isEmpty() ||
            name.trim().isEmpty() || age <= 0) {

            System.out.println("Invalid Patient Details");
            sc.close();
            return;
        }

        System.out.print(
            "Is Emergency Patient? (true/false): ");
        boolean emergency = sc.nextBoolean();

        System.out.print(
            "Is Senior Citizen? (true/false): ");
        boolean senior = sc.nextBoolean();

        Patient p = new Patient(
            id, name, age, emergency, senior);

        System.out.println("\nPatient Registered Successfully");

        Appointment a =
            new Appointment("Tele-Consultation");

        a.book();

        QueueManager q = new QueueManager();
        q.selectPatient(p);

        System.out.print(
            "\nIs patient eligible for subsidy? (true/false): ");

        boolean subsidy = sc.nextBoolean();

        Bill b = new Bill(500);
        b.display(subsidy);

        System.out.println(
            "\nDaily Summary: 1 patient registered");

        sc.close();
    }
}
