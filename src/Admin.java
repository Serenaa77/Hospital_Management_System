import java.util.*;

public class Admin {
    Scanner sc = new Scanner(System.in);

    String username = "serena";
    String password = "1234";

    public boolean login() {
        System.out.print("Enter Username: ");
        String u = sc.nextLine();
        System.out.print("Enter Password: ");
        String p = sc.nextLine();

        if (u.equals(username) && p.equals(password)) {
            System.out.println("Login Successful!");
            return true;
        }
        System.out.println("Invalid credentials!");
        return false;
    }

    public void adminMenu() {
        while (true) {
            System.out.println("\n===== ADMIN PANEL =====");
            System.out.println("1. Manage Patients");
            System.out.println("2. Manage Doctors");
            System.out.println("3. Appointments");
            System.out.println("4. Billing System");
            System.out.println("5. Emergency Mode");
            System.out.println("6. Logout");
            System.out.println("7. View Appointments");
            System.out.println("8. View Bills");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1: Patient.menu(); break;
                case 2: Doctor.menu(); break;
                case 3: Appointment.menu(); break;
                case 4: Billing.menu(); break;
                case 5: EmergencyMode.menu(); break;
                case 6: return;
                case 7: Appointment.viewAllAppointments(); break;
                case 8: Billing.viewAllBills(); break;
                default: System.out.println("Invalid!");
            }
        }
    }
}
