class Patient {
    int id;
    String name;

    Patient(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void appointment() {
        System.out.println("Regular appointment");
    }

    void appointment(String type) {
        System.out.println("Appointment Type: " + type);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Patient)) {
            return false;
        }

        Patient other = (Patient) obj;
        return id == other.id;
    }

    public int hashCode() {
        return Integer.hashCode(id);
    }
}

class EmergencyPatient extends Patient {
    EmergencyPatient(int id, String name) {
        super(id, name);
    }

    @Override
    void appointment() {
        System.out.println("Emergency Appointment - High Priority");
    }
}

public class Main {
    public static void main(String[] args) {
        Patient p1 = new Patient(101, "Rahul");
        Patient p2 = new Patient(101, "Rahul");

        p1.appointment();
        p1.appointment("Tele-consultation");

        Patient p3 = new EmergencyPatient(102, "Priya");
        p3.appointment();

        System.out.println("Same Patient ID: " + p1.equals(p2));
        System.out.println("Hash Code: " + p1.hashCode());
    }
}
