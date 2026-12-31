
import java.time.LocalDate;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {

        String patientId = "P101";
        String patientName = "Rahul";
        int age = 25;

        LocalDate appointmentDate =
            LocalDate.of(2027, 1, 10);

        LocalTime appointmentTime =
            LocalTime.of(10, 0);

        int tokenNumber = 101;
        double consultationFee = 500.0;
        boolean paymentStatus = false;

        String[] doctors = {
            "Dr. Ravi", "Dr. Kumar", "Dr. Priya"
        };

        String[][] slots = {
            {"09:00 AM", "10:00 AM"},
            {"11:00 AM", "12:00 PM"},
            {"02:00 PM", "03:00 PM"}
        };

        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Age: " + age);
        System.out.println("Appointment Date: " + appointmentDate);
        System.out.println("Appointment Time: " + appointmentTime);
        System.out.println("Token Number: " + tokenNumber);
        System.out.println("Consultation Fee: " + consultationFee);
        System.out.println("Payment Status: " + paymentStatus);

        System.out.println("\nDoctor List:");
        for (String doctor : doctors) {
            System.out.println(doctor);
        }

        System.out.println("\nAppointment Slots:");
        for (int i = 0; i < slots.length; i++) {
            for (int j = 0; j < slots[i].length; j++) {
                System.out.print(slots[i][j] + " ");
            }
            System.out.println();
        }
    }
}
