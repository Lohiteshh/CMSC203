import java.util.Scanner;

public class PatientDriverApp {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

        // Creating Patient instance
        System.out.println("Enter Patient's First Name:");
        String firstName = scanner.nextLine();
        System.out.println("Enter Patient's Middle Name:");
        String middleName = scanner.nextLine();
        System.out.println("Enter Patient's Last Name:");
        String lastName = scanner.nextLine();
        System.out.println("Enter Patient's Street Address:");
        String streetAddress = scanner.nextLine();
        System.out.println("Enter Patient's City:");
        String city = scanner.nextLine();
        System.out.println("Enter Patient's State:");
        String state = scanner.nextLine();
        System.out.println("Enter Patient's ZIP Code:");
        String zipCode = scanner.nextLine();
        System.out.println("Enter Patient's Phone Number:");
        String phoneNumber = scanner.nextLine();
        System.out.println("Enter Emergency Contact Name:");
        String emergencyContactName = scanner.nextLine();
        System.out.println("Enter Emergency Contact Phone Number:");
        String emergencyContactPhone = scanner.nextLine();

        Patient patient = new Patient(firstName, middleName, lastName, streetAddress, city, state, zipCode, phoneNumber, emergencyContactName, emergencyContactPhone);

        // Creating Procedure instances
        Procedure procedure1 = new Procedure();
        Procedure procedure2 = new Procedure("Physical Exam", "07/20/2019");
        Procedure procedure3 = new Procedure("X-ray", "07/20/2019", "Dr. Jamison", 5500.43);

        // Setting the remaining attributes for procedure1
        procedure1.setProcedureName("Blood Test");
        procedure1.setProcedureDate("07/20/2019");
        procedure1.setPractitionerName("Dr. Smith");
        procedure1.setCharges(1400.75);

        // Setting the remaining attributes for procedure2
        procedure2.setPractitionerName("Dr. Irvine");
        procedure2.setCharges(3250.0);

        // Display patient information
        displayPatient(patient);

        // Display procedure information
        System.out.println("\n"+"\t"+"Procedure: " + procedure1);
        System.out.println("\n"+"\t"+"Procedure: " + procedure2);
        System.out.println("\n"+"\t"+"Procedure: " + procedure3);

        // Calculate and display total charges
        double totalCharges = calculateTotalCharges(procedure1, procedure2, procedure3);
        System.out.printf("\n"+"Total Charges:\t$%,.2f%n", totalCharges);
        
        System.out.println("\n"+"Student Name: Lohitesh Marella");
        System.out.println("MC#: M21101203");
        System.out.println("Due Date: 07/01/2024");

        scanner.close();
    }

	public static void displayPatient(Patient patient) {
        System.out.println("Patient info:");
        System.out.println("  "+"Name: " + patient.buildFullName());
        System.out.println("  "+"Address: " + patient.buildAddress());
        System.out.println("  "+"EmergencyContact: " + patient.buildEmergencyContact());
    }

    public static double calculateTotalCharges(Procedure procedure1, Procedure procedure2, Procedure procedure3) {
        return procedure1.getCharges() + procedure2.getCharges() + procedure3.getCharges();
    }
}