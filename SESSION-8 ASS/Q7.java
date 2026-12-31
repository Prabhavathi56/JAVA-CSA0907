
class Patient {

    void calculatePriority() {
        System.out.println("Normal Priority");
    }

    void calculatePriority(int age) {
        System.out.println("Patient Age: " + age);
    }
}

class EmergencyPatient extends Patient {

    @Override
    void calculatePriority() {
        System.out.println("Emergency: Highest Priority");
    }
}

class SeniorPatient extends Patient {

    @Override
    void calculatePriority() {
        System.out.println("Senior Citizen Priority");
    }
}

public class Main {
    public static void main(String[] args) {

        Patient[] patients = {
            new Patient(),
            new EmergencyPatient(),
            new SeniorPatient()
        };

        System.out.println("Patient Priority:");

        for (Patient p : patients) {
            p.calculatePriority();
        }

        Patient p = new Patient();

        System.out.println("\nMethod Overloading:");
        p.calculatePriority(65);

        System.out.println("\nObject Methods:");
        System.out.println(p.toString());
        System.out.println("Hash Code: " + p.hashCode());
        System.out.println("Equals: " + p.equals(p));
    }
}
