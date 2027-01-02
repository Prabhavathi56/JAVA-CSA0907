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
        System.out.println("Patient Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Doctor {
    String name, specialization;

    Doctor(String name, String specialization) {
        this.name = name;
        this.specialization = specialization;
    }

    void display() {
        System.out.println("Doctor: " + name);
        System.out.println("Specialization: " + specialization);
    }
}

public class Main {
    public static void main(String[] args) {
        Patient p = new Patient(102, "Priya", 28);
        Doctor d = new Doctor("Dr. Arun", "General Medicine");

        System.out.println("Patient Details:");
        p.display();

        System.out.println("\nDoctor Details:");
        d.display();
    }
}
