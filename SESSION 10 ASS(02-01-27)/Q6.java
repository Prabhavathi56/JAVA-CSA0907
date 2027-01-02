class Patient {
    int id;
    String name;

    Patient(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println("Patient ID: " + id);
        System.out.println("Patient Name: " + name);
    }
}

class WalkInPatient extends Patient {
    WalkInPatient(int id, String name) {
        super(id, name);
    }

    void type() {
        System.out.println("Type: Walk-in Patient");
    }
}

class AppointmentPatient extends Patient {
    AppointmentPatient(int id, String name) {
        super(id, name);
    }

    void type() {
        System.out.println("Type: Appointment Patient");
    }
}

class EmergencyPatient extends Patient {
    EmergencyPatient(int id, String name) {
        super(id, name);
    }

    void type() {
        System.out.println("Type: Emergency Patient");
    }
}

public class Main {
    public static void main(String[] args) {
        WalkInPatient p1 = new WalkInPatient(101, "Rahul");
        AppointmentPatient p2 = new AppointmentPatient(102, "Priya");
        EmergencyPatient p3 = new EmergencyPatient(103, "Arun");

        p1.display();
        p1.type();

        System.out.println();

        p2.display();
        p2.type();

        System.out.println();

        p3.display();
        p3.type();
    }
}
