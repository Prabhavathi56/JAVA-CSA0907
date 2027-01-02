interface Notifiable {
    void sendNotification();
}

interface QueueEligible {
    void checkQueue();
}

abstract class Patient {
    String name;

    Patient(String name) {
        this.name = name;
    }

    abstract void displayDetails();
}

class RegisteredPatient extends Patient
        implements Notifiable, QueueEligible {

    RegisteredPatient(String name) {
        super(name);
    }

    void displayDetails() {
        System.out.println("Patient Name: " + name);
    }

    public void sendNotification() {
        System.out.println("Appointment notification sent");
    }

    public void checkQueue() {
        System.out.println("Patient added to appointment queue");
    }
}

public class Main {
    public static void main(String[] args) {
        RegisteredPatient p = new RegisteredPatient("Anitha");

        p.displayDetails();
        p.sendNotification();
        p.checkQueue();
    }
}
