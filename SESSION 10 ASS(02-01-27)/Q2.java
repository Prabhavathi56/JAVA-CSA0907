public class Main {
    public static void main(String[] args) {
        int patientId = 101;
        String name = "Anitha";
        int age = 30;
        double fee = 250.50;
        boolean confirmed = true;

        String[] doctors = {
            "Dr. Kumar", "Dr. Priya", "Dr. Ravi"
        };

        String[] slots = {
            "10:00 AM", "11:00 AM", "12:00 PM"
        };

        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Fee: " + fee);
        System.out.println("Confirmed: " + confirmed);

        System.out.println("\nAvailable Doctors:");
        for (String doctor : doctors) {
            System.out.println(doctor);
        }

        System.out.println("\nAppointment Slots:");
        for (String slot : slots) {
            System.out.println(slot);
        }
    }
}
