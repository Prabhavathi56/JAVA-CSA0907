
public class Q3 {

    // Find the next available appointment slot
    static int findAppointmentSlot(boolean[] slots) {

        for (int i = 0; i < slots.length; i++) {

            if (slots[i] == false) {
                slots[i] = true;
                return i;
            }
        }

        return -1;
    }

    // Select next patient based on priority
    static String selectNextPatient(
            String[] names, String[] types, int count) {

        // Emergency patients get first priority
        for (int i = 0; i < count; i++) {
            if (types[i].equalsIgnoreCase("Emergency")) {
                return names[i];
            }
        }

        // Senior citizens get second priority
        for (int i = 0; i < count; i++) {
            if (types[i].equalsIgnoreCase("Senior")) {
                return names[i];
            }
        }

        // Select normal patient
        if (count > 0) {
            return names[0];
        }

        return "No patients waiting";
    }

    public static void main(String[] args) {

        boolean[] slots = {true, false, true, false, false};

        System.out.println("COMMUNITY HEALTH CENTRE");
        System.out.println("------------------------");

        int availableSlot = findAppointmentSlot(slots);

        if (availableSlot != -1) {
            System.out.println(
                "Appointment allocated to slot: " + (availableSlot + 1));
        } else {
            System.out.println("No appointment slot available");
        }

        String[] patientNames = {
            "Arun", "Priya", "Ravi", "Kumar"
        };

        String[] patientTypes = {
            "Normal", "Emergency", "Senior", "Normal"
        };

        String nextPatient =
            selectNextPatient(patientNames, patientTypes,
                              patientNames.length);

        System.out.println("Next Patient: " + nextPatient);

        // Demonstrating switch statement
        String patientCategory = "Emergency";

        switch (patientCategory) {
            case "Emergency":
                System.out.println("Priority: Immediate");
                break;

            case "Senior":
                System.out.println("Priority: High");
                break;

            default:
                System.out.println("Priority: Normal");
        }
    }
}
