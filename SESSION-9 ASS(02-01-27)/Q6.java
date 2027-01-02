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
}

class AppointmentPatient extends Patient {

    int token;

    AppointmentPatient(String name, int age, int token) {
        super(name, age);
        this.token = token;
    }

    void showToken() {
        System.out.println("Token: " + token);
    }
}

class EmergencyPatient extends Patient {

    EmergencyPatient(String name, int age) {
        super(name, age);
    }

    void emergencyStatus() {
        System.out.println("Emergency Priority");
    }
}

public class Main {
    public static void main(String[] args) {

        WalkInPatient w = new WalkInPatient("Anu", 30);
        AppointmentPatient a =
                new AppointmentPatient("Ravi", 40, 101);
        EmergencyPatient e =
                new EmergencyPatient("Meena", 50);

        w.display();
        a.display();
        a.showToken();

        e.display();
        e.emergencyStatus();
    }
}
