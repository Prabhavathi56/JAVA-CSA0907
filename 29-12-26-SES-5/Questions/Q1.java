
class Patient {
    int patientId;
    String name;
    int age;
    String patientType;

    Patient(int patientId, String name, int age, String patientType) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.patientType = patientType;
    }

    void displayPatient() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Patient Type: " + patientType);
    }
}

class Doctor {
    int doctorId;
    String doctorName;
    String specialization;

    Doctor(int doctorId, String doctorName, String specialization) {
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.specialization = specialization;
    }

    void displayDoctor() {
        System.out.println("Doctor ID: " + doctorId);
        System.out.println("Doctor Name: " + doctorName);
        System.out.println("Specialization: " + specialization);
    }
}

class Appointment {
    int tokenNumber;
    String appointmentDate;
    String appointmentTime;

    Appointment(int tokenNumber, String appointmentDate,
                String appointmentTime) {
        this.tokenNumber = tokenNumber;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
    }

    void displayAppointment() {
        System.out.println("Token Number: " + tokenNumber);
        System.out.println("Appointment Date: " + appointmentDate);
        System.out.println("Appointment Time: " + appointmentTime);
    }
}

class Bill {
    double consultationFee;

    Bill(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    void displayBill() {
        System.out.println("Consultation Fee: Rs." + consultationFee);
    }
}

public class Q1 {
    public static void main(String[] args) {

        Patient p = new Patient(101, "Arun", 25, "Walk-in");
        Doctor d = new Doctor(201, "Dr. Kumar", "General Medicine");
        Appointment a = new Appointment(1, "29-12-2026", "10:30 AM");
        Bill b = new Bill(300.00);

        System.out.println("COMMUNITY HEALTH CENTRE");
        System.out.println("------------------------------");

        System.out.println("\nPATIENT DETAILS");
        p.displayPatient();

        System.out.println("\nDOCTOR DETAILS");
        d.displayDoctor();

        System.out.println("\nAPPOINTMENT DETAILS");
        a.displayAppointment();

        System.out.println("\nBILL DETAILS");
        b.displayBill();
    }
}

