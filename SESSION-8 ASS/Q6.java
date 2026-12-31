
class Patient {
    String name;
    int age;

    Patient(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class WalkInPatient extends Patient {

    WalkInPatient(String name, int age) {
        super(name, age);
    }

    void showType() {
        System.out.println("Patient Type: Walk-in");
    }
}

class AppointmentPatient extends Patient {

    AppointmentPatient(String name, int age) {
        super(name, age);
    }

    void showType() {
        System.out.println("Patient Type: Appointment");
    }
}

class EmergencyPatient extends Patient {

    EmergencyPatient(String name, int age) {
        super(name, age);
    }

    void showType() {
        System.out.println("Patient Type: Emergency");
        System.out.println("Priority: Highest");
    }
}

public class Main {
    public static void main(String[] args) {

        WalkInPatient p1 =
            new WalkInPatient("Rahul", 25);

        AppointmentPatient p2 =
            new AppointmentPatient("Priya", 30);

        EmergencyPatient p3 =
            new EmergencyPatient("Kumar", 45);

        p1.display();
        p1.showType();

        System.out.println();

        p2.display();
        p2.showType();

        System.out.println();

        p3.display();
        p3.showType();
    }
}
