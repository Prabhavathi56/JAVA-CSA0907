
class Patient {

    private int patientId;
    private String patientName;
    private int age;
    private double consultationFee;

    // Constructor
    public Patient(int id, String name, int age,
                   double fee) {
        this.patientId = id;
        this.patientName = name;
        setAge(age);
        setConsultationFee(fee);
    }

    // Getter methods
    public int getPatientId() {
        return patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public int getAge() {
        return age;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    // Setter methods with validation
    public void setAge(int age) {
        if (age > 0 && age <= 120) {
            this.age = age;
        } else {
            System.out.println("Invalid age!");
        }
    }

    public void setConsultationFee(double fee) {
        if (fee >= 0) {
            this.consultationFee = fee;
        } else {
            System.out.println("Invalid fee!");
        }
    }

    public void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Age: " + age);
        System.out.println("Consultation Fee: Rs." 
                + consultationFee);
    }
}

public class Q9 {
    public static void main(String[] args) {

        Patient p = new Patient(101, "Arun", 25, 300);

        System.out.println("PATIENT INFORMATION");
        p.displayDetails();

        System.out.println();

        System.out.println("Updating Patient Details");

        p.setAge(26);
        p.setConsultationFee(350);

        p.displayDetails();

        System.out.println();

        // Testing invalid values
        p.setAge(150);
        p.setConsultationFee(-100);
    }
}
