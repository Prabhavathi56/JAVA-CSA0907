public class Main {
    public static void main(String[] args) {
        int age = 65;
        boolean emergency = false;

        if (emergency) {
            System.out.println("Priority: Emergency");
        } else if (age >= 60) {
            System.out.println("Priority: Senior Citizen");
        } else {
            System.out.println("Priority: Normal");
        }

        String[] slots = {
            "9:00 AM", "10:00 AM", "11:00 AM", "12:00 PM"
        };

        System.out.println("\nAvailable Appointment Slots:");

        for (int i = 0; i < slots.length; i++) {
            System.out.println((i + 1) + ". " + slots[i]);
        }
    }
}
