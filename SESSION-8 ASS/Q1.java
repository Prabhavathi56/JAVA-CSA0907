
class Patient {
    String patientId;
    String name;
    int age;

    void registerPatient() {
        System.out.println("Patient Registered");
    }
}

class Doctor {
    String doctorId;
    String name;
    String specialization;

    void displayDoctor() {
        System.out.println("Doctor: " + name);
        System.out.println("Specialization: " + specialization);
    }
}

class Appointment {
    int tokenNumber;
    String date;
    String time;

    void bookAppointment() {
        System.out.println("Appointment Booked");
    }
}

class Bill {
    double fee;

    void generateBill() {
        System.out.println("Consultation Fee: Rs." + fee);
    }
}

public class Main {
    public static void main(String[] args) {
        Patient p = new Patient();
        p.patientId = "P101";
        p.name = "Rahul";
        p.age = 25;
        p.registerPatient();

        Doctor d = new Doctor();
        d.name = "Dr. Ravi";
        d.specialization = "Cardiology";
        d.displayDoctor();

        Appointment a = new Appointment();
        a.tokenNumber = 101;
        a.bookAppointment();

        Bill b = new Bill();
        b.fee = 500;
        b.generateBill();
    }
}
