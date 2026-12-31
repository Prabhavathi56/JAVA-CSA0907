
package application;

import model.Patient;

public class Main {

    public static void main(String[] args) {

        try {

            Patient p = new Patient(
                "P101", "Rahul", 25, 500);

            System.out.println("Patient Details:");
            p.display();

        } catch (IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}
