class HealthCentre {

    static int token = 100;
    static int patientCount = 0;

    String patientName;

    HealthCentre(String name) {
        patientName = name;
        patientCount++;
    }

    static int generateToken() {
        return token++;
    }

    static void displayCount() {
        System.out.println("Total Patients: " + patientCount);
    }
}

public class Main {
    public static void main(String[] args) {

        HealthCentre p1 = new HealthCentre("Anu");
        HealthCentre p2 = new HealthCentre("Ravi");

        System.out.println(p1.patientName);
        System.out.println("Token: " + HealthCentre.generateToken());

        System.out.println(p2.patientName);
        System.out.println("Token: " + HealthCentre.generateToken());

        HealthCentre.displayCount();
    }
}
