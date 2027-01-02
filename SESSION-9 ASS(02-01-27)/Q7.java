class Patient {

    int calculatePriority() {
        return 1;
    }

    int calculatePriority(boolean senior) {
        return senior ? 2 : 1;
    }
}

class SeniorPatient extends Patient {

    @Override
    int calculatePriority() {
        return 2;
    }
}

class EmergencyPatient extends Patient {

    @Override
    int calculatePriority() {
        return 3;
    }
}

public class Main {
    public static void main(String[] args) {

        Patient[] patients = {
            new Patient(),
            new SeniorPatient(),
            new EmergencyPatient()
        };

        for (Patient p : patients) {
            System.out.println(
                "Priority: " + p.calculatePriority()
            );
        }

        Patient p = new Patient();

        System.out.println(
            "Overloaded Priority: " +
            p.calculatePriority(true)
        );
    }
}
