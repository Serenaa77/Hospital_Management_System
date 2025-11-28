import java.util.*;

public class Main {
    static Admin admin = new Admin();

    public static void main(String[] args) {
        CsvUtils.loadAllData(); // Load CSV data on startup
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Login as Admin");
            System.out.println("2. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            if (ch == 1) {
                if (admin.login()) admin.adminMenu();
            } else if (ch == 2) {
                CsvUtils.saveAllData();
                System.out.println("Exiting...");
                break;
            } else System.out.println("Invalid choice!");
        }
    }
}
