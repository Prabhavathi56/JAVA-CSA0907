
import java.time.LocalDate;
import java.time.LocalTime;

public class Q2 {

    public static void main(String[] args) {

        // Patient details
        int patientId = 101;
        int age = 65;
        String patientName = "Arun";

        // Appointment details
        LocalDate appointmentDate = LocalDate.of(2026, 12, 29);
        LocalTime appointmentTime = LocalTime.of(10, 30);

        // Token number
        int tokenNumber = 1;

        // Consultation fee
        double consultationFee = 300.00;

        // Payment status
        boolean paymentStatus = true;

        // Doctor names
        String[] doctors = {
            "Dr. Kumar",
            "Dr. Priya",
            "Dr. Ravi"
        };

        // Doctor time slots (jagged array)
        String[][] timeSlots = {
            {"09:00 AM", "10:00 AM"},
            {"10:30 AM", "11:30 AM", "12:00 PM"},
            {"02:00 PM", "03:00 PM"}
        };

        // Waiting lists for doctors
        int[][] waitingLists = {
            {101, 102},
            {103, 104, 105},
            {106}
        };

        System.out.println("COMMUNITY HEALTH CENTRE");
        System.out.println("------------------------------");

        System.out.println("\nPATIENT DETAILS");
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Age: " + age);

        System.out.println("\nAPPOINTMENT DETAILS");
        System.out.println("Date: " + appointmentDate);
        System.out.println("Time: " + appointmentTime);
        System.out.println("Token Number: " + tokenNumber);

        System.out.println("\nPAYMENT DETAILS");
        System.out.println("Consultation Fee: Rs." + consultationFee);
        System.out.println("Payment Status: " +
                (paymentStatus ? "Paid" : "Pending"));

        System.out.println("\nDOCTOR SCHEDULES");

        for (int i = 0; i < doctors.length; i++) {
            System.out.println("\nDoctor: " + doctors[i]);

            System.out.println("Available Slots:");
            for (int j = 0; j < timeSlots[i].length; j++) {
                System.out.println(timeSlots[i][j]);
            }

            System.out.println("Waiting Patient IDs:");
            for (int j = 0; j < waitingLists[i].length; j++) {
                System.out.println(waitingLists[i][j]);
            }
        }
    }
}
