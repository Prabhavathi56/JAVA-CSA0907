
abstract class Patient {

    String name;

    Patient(String name) {
        this.name = name;
    }

    abstract void calculatePriority();

    void displayName() {
        System.out.println("Patient Name: " + name);
    }
}

interface Notifiable {

    void sendNotification();

    default void showMessage() {
        System.out.println("Notification Service Active");
    }
}

interface Payable {
    void makePayment();
}

class EmergencyPatient extends Patient
        implements Notifiable, Payable {

    EmergencyPatient(String name) {
        super(name);
    }

    @Override
    void calculatePriority() {
        System.out.println("Highest Priority");
    }

    public void sendNotification() {
        System.out.println("Emergency Notification Sent");
    }

    public void makePayment() {
        System.out.println("Payment Completed");
    }
}

public class Main {
    public static void main(String[] args) {

        EmergencyPatient p =
            new EmergencyPatient("Rahul");

        p.displayName();
        p.calculatePriority();
        p.sendNotification();
        p.makePayment();
        p.showMessage();
    }
}
