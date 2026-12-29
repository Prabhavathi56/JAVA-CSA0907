
import java.util.Scanner;

class Patient {
    int patientId;
    String patientName;
    int age;
    String patientType;

    Patient(int id, String name, int age, String type) {
        patientId = id;
        patientName = name;
        this.age = age;
        patientType = type;
    }
}

class Appointment {
    int tokenNumber;
    String doctorName;
    String time;

    Appointment(int token, String doctor, String time) {
        tokenNumber = token;
        doctorName = doctor;
        this.time = time;
    }

    void displayAppointment() {
        System.out.println("Token Number: " + tokenNumber);
        System.out.println("Doctor: " + doctorName);
        System.out.println("Appointment Time: " + time);
    }
}

class Bill {
    double fee;

    Bill(double fee) {
        this.fee = fee;
    }

    void displayBill() {
        System.out.println("Consultation Fee: Rs." + fee);
        System.out.println("Payment Status: Paid");
    }
}

public class Q10 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("COMMUNITY HEALTH CENTRE");
        System.out.println("-----------------------");

        // Patient registration
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Patient Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        if (age <= 0 || age > 120) {
            System.out.println("Invalid age. Registration cancelled.");
            sc.close();
            return;
        }

        System.out.println("Select Patient Type:");
        System.out.println("1. Regular");
        System.out.println("2. Senior");
        System.out.println("3. Emergency");

        int choice = sc.nextInt();

        String type;
        int token;
        double fee;
        String time;

        switch (choice) {
            case 1:
                type = "Regular";
                token = 101;
                fee = 300;
                time = "10:00 AM";
                break;

            case 2:
                type = "Senior";
                token = 102;
                fee = 200;
                time = "10:30 AM";
                break;

            case 3:
                type = "Emergency";
                token = 103;
                fee = 0;
                time = "Immediate";
                break;

            default:
                System.out.println("Invalid patient type.");
                sc.close();
                return;
        }

        Patient p = new Patient(id, name, age, type);

        Appointment a =
            new Appointment(token, "Dr. Kumar", time);

        Bill b = new Bill(fee);

        // Display patient information
        System.out.println("\nPATIENT REGISTRATION SUCCESSFUL");
        System.out.println("Patient ID: " + p.patientId);
        System.out.println("Patient Name: " + p.patientName);
        System.out.println("Patient Age: " + p.age);
        System.out.println("Patient Type: " + p.patientType);

        // Appointment information
        System.out.println("\nAPPOINTMENT DETAILS");
        a.displayAppointment();

        // Billing information
        System.out.println("\nBILL DETAILS");
        b.displayBill();

        System.out.println("\nThank you for visiting!");

        sc.close();
    }
}
