
public class Main {
    public static void main(String[] args) {

        String[] slots = {
            "09:00 AM", "10:00 AM", "11:00 AM"
        };

        boolean[] available = {true, false, true};

        System.out.println("Appointment Allocation:");

        boolean found = false;

        for (int i = 0; i < slots.length; i++) {
            if (available[i]) {
                System.out.println(
                    "Appointment Confirmed: " + slots[i]);
                available[i] = false;
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No Appointment Slot Available");
        }

        String[] patients = {
            "Normal Patient",
            "Senior Citizen",
            "Emergency Patient"
        };

        int[] priority = {3, 2, 1};

        int selected = -1;

        for (int i = 0; i < priority.length; i++) {
            if (selected == -1 ||
                priority[i] < priority[selected]) {
                selected = i;
            }
        }

        System.out.println("\nNext Patient:");
        System.out.println(patients[selected]);
    }
}
