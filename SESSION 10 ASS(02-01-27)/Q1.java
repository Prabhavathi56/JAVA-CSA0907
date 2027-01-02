class Patient {
    int id, age;
    String name;

    Patient(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Patient ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Doctor {
    int id;
    String name, specialization;

    Doctor(int id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }

    void display() {
        System.out.println("Doctor ID: " + id);
        System.out.println("Doctor: " + name);
        System.out.println("Specialization: " + specialization);
    }
}

class Appointment {
    int appointmentId;
    Patient patient;
    Doctor doctor;

    Appointment(int id, Patient p, Doctor d) {
        appointmentId = id;
        patient = p;
        doctor = d;
    }

    void display() {
        System.out.println("Appointment ID: " + appointmentId);
        patient.display();
        doctor.display();
    }
}

public class Main {
    public static void main(String[] args) {
        Patient p = new Patient(101, "Rahul", 25);
        Doctor d = new Doctor(201, "Dr. Kumar", "Cardiology");
        Appointment a = new Appointment(301, p, d);
        a.display();
    }
}
