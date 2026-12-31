
class Patient {
    String patientId;
    String name;
    int age;

    Patient(String patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }

    Patient(String patientId, String name, int age) {
        this(patientId, name);
        this.age = age;
    }

    void display() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Doctor {
    String doctorName;
    String specialization;

    Doctor(String doctorName, String specialization) {
        this.doctorName = doctorName;
        this.specialization = specialization;
    }

    void display() {
        System.out.println("Doctor: " + doctorName);
        System.out.println("Specialization: " + specialization);
    }
}

class Appointment extends Patient {
    int tokenNumber;

    Appointment(String id, String name, int age, int token) {
        super(id, name, age);
        this.tokenNumber = token;
    }

    void showAppointment() {
        display();
        System.out.println("Token Number: " + tokenNumber);
    }
}

class Bill {
    double fee;

    Bill(double fee) {
        this.fee = fee;
    }

    void displayBill() {
        System.out.println("Consultation Fee: Rs." + fee);
    }
}

public class Main {
    public static void main(String[] args) {

        Appointment a =
            new Appointment("P101", "Rahul", 25, 101);

        Doctor d =
            new Doctor("Dr. Ravi", "Cardiology");

        Bill b = new Bill(500);

        a.showAppointment();
        d.display();
        b.displayBill();
    }
}
