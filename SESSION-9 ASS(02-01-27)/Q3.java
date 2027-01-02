import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Patient Age: ");
        int age = sc.nextInt();

        System.out.print("Is Emergency? (true/false): ");
        boolean emergency = sc.nextBoolean();

        if (emergency) {
            System.out.println("Emergency Priority");
        }
        else if (age >= 60) {
            System.out.println("Senior Citizen Priority");
        }
        else {
            System.out.println("Normal Priority");
        }

        System.out.println("\nAvailable Appointment Slots:");

        String[] slots = {"9 AM", "10 AM", "11 AM"};

        for (int i = 0; i < slots.length; i++) {
            System.out.println((i + 1) + ". " + slots[i]);
        }

        System.out.print("Select Slot: ");
        int choice = sc.nextInt();

        if (choice >= 1 && choice <= slots.length) {
            System.out.println("Appointment Confirmed: "
                    + slots[choice - 1]);
        }
        else {
            System.out.println("No Slot Available");
        }

        sc.close();
    }
}
