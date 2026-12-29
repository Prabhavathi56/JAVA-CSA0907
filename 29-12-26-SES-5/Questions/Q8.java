
abstract class Patient {
    int patientId;
    String patientName;

    Patient(int id, String name) {
        patientId = id;
        patientName = name;
    }

    // Abstract method
    abstract void calculateFee();

    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + patientName);
    }
}

// First interface
interface Appointment {
    void bookAppointment();
}

// Second interface
interface Payment {
    void makePayment();

    // Default method
    default void paymentStatus() {
        System.out.println("Payment Status: Completed");
    }

    // Static method
    static void hospitalName() {
        System.out.println("Community Health Centre");
    }
}

// Child class implementing multiple interfaces
class RegularPatient extends Patient
        implements Appointment, Payment {

    RegularPatient(int id, String name) {
        super(id, name);
    }

    @Override
    void calculateFee() {
        System.out.println("Consultation Fee: Rs.300");
    }

    @Override
    public void bookAppointment() {
        System.out.println("Appointment booked successfully");
    }

    @Override
    public void makePayment() {
        System.out.println("Payment of Rs.300 completed");
    }
}

public class Q8 {
    public static void main(String[] args) {

        RegularPatient p =
            new RegularPatient(101, "Arun");

        Payment.hospitalName();

        System.out.println();

        p.displayDetails();
        p.calculateFee();
        p.bookAppointment();
        p.makePayment();
        p.paymentStatus();
    }
}
