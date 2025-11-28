import java.util.*;

public class Billing {
    public static List<Billing> bills = new ArrayList<>();

    int id;
    int patientId;
    double amount;

    public Billing(int id, int pid, double amt) {
        this.id = id;
        this.patientId = pid;
        this.amount = amt;
    }

    public String toCSV() {
        return id + "," + patientId + "," + amount;
    }

    public static void menu() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Bill ID: "); int id = sc.nextInt();
        System.out.print("Patient ID: "); int pid = sc.nextInt();
        System.out.print("Amount: "); double amt = sc.nextDouble();

        bills.add(new Billing(id, pid, amt));
        System.out.println("Bill generated successfully!");
    }

    public static void viewAllBills() {
        if (bills.isEmpty()) {
            System.out.println("No bills found!");
            return;
        }
        for (Billing b : bills) {
            Patient p = Patient.patientList.stream().filter(pt -> pt.id == b.patientId).findFirst().orElse(null);
            System.out.println("Bill ID: " + b.id + " | Patient: " + (p != null ? p.name : "Unknown") + " | Amount: " + b.amount);
        }
    }
}
