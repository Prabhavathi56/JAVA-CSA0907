class Patient {
    String name;
    int age;

    Patient(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Patient: " + name);
        System.out.println("Age: " + age);
    }
}

class Doctor {
    String name;
    double fee;

    Doctor(String name, double fee) {
        this.name = name;
        this.fee = fee;
    }

    void display() {
        System.out.println("Doctor: " + name);
        System.out.println("Fee: " + fee);
    }
}

class Appointment {
    int token;

    Appointment(int token) {
        this.token = token;
    }
}

public class Main {
    public static void main(String[] args) {

        Patient p = new Patient("Anu", 65);
        Doctor d = new Doctor("Dr. Kumar", 300);
        Appointment a = new Appointment(101);

        p.display();
        d.display();

        System.out.println("Token Number: " + a.token);
    }
}
