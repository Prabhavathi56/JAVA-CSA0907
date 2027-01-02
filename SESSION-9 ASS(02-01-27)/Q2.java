import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {

        String patientId = "P101";
        int age = 65;

        LocalDate date = LocalDate.of(2027, 1, 5);
        LocalTime time = LocalTime.of(10, 30);

        long token = 1001;
        BigDecimal fee = new BigDecimal("350.00");

        String[] doctors = {"D101", "D102", "D103"};

        String[][] slots = {
            {"09:00", "10:00"},
            {"09:30", "10:30"},
            {"11:00", "12:00"}
        };

        System.out.println("Patient ID: " + patientId);
        System.out.println("Age: " + age);
        System.out.println("Appointment Date: " + date);
        System.out.println("Appointment Time: " + time);
        System.out.println("Token: " + token);
        System.out.println("Consultation Fee: " + fee);

        for (int i = 0; i < doctors.length; i++) {
            System.out.println(doctors[i] + " Available Slots:");
            for (String slot : slots[i]) {
                System.out.println(slot);
            }
        }
    }
}
