
class Patient {

    int patientId;
    String name;
    int age;

    // Default constructor
    Patient() {
        this(101, "Arun", 25);
    }

    // Parameterized constructor
    Patient(int patientId, String name, int age) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
    }

    void displayPatient() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
        System.out.println("Age: " + age);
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

class Appointment extends Patient {

    int tokenNumber;
    String appointmentTime;

    Appointment(int patientId, String name, int age,
                int tokenNumber, String appointmentTime) {

        super(patientId, name, age);
        this.tokenNumber = tokenNumber;
        this.appointmentTime = appointmentTime;
    }

    void displayAppointment() {
        displayPatient();
        System.out.println("Token Number: " + tokenNumber);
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

public class Q4 {

    public static void main(String[] args) {

        Patient p1 = new Patient();
        Patient p2 = new Patient(102, "Priya", 45);

        Doctor doctor = new Doctor(
            201, "Dr. Kumar", "General Medicine");

        Appointment appointment = new Appointment(
            103, "Ravi", 60, 1, "10:30 AM");

        Bill bill = new Bill(300.00);

        System.out.println("COMMUNITY HEALTH CENTRE");
        System.out.println("-------------------------");

        System.out.println("\nPATIENT 1");
        p1.displayPatient();

        System.out.println("\nPATIENT 2");
        p2.displayPatient();

        System.out.println("\nDOCTOR DETAILS");
        doctor.displayDoctor();

        System.out.println("\nAPPOINTMENT DETAILS");
        appointment.displayAppointment();

        System.out.println("\nBILL DETAILS");
        bill.displayBill();
    }
}
