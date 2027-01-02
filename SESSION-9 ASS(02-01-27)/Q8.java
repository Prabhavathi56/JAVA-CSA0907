abstract class Patient {

    String name;

    Patient(String name) {
        this.name = name;
    }

    abstract void display();
}

interface Notifiable {

    void sendNotification();

    default void showStatus() {
        System.out.println("Notification Processed");
    }
}

interface QueueEligible {

    int calculatePriority();
}

class RegisteredPatient extends Patient
        implements Notifiable, QueueEligible {

    RegisteredPatient(String name) {
        super(name);
    }

    void display() {
        System.out.println("Patient Name: " + name);
    }

    public void sendNotification() {
        System.out.println("Appointment Notification Sent");
    }

    public int calculatePriority() {
        return 2;
    }
}

public class Main {
    public static void main(String[] args) {

        RegisteredPatient p =
                new RegisteredPatient("Anu");

        p.display();
        p.sendNotification();
        p.showStatus();

        System.out.println(
            "Priority: " + p.calculatePriority()
        );
    }
}
