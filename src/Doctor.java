import java.util.*;

public class Doctor {
    public static List<Doctor> doctorList = new ArrayList<>();

    int id;
    String name;
    String specialization;
    String shiftStart;
    String shiftEnd;
    String breakStart;
    String breakEnd;

    public Doctor(int id, String name, String spec, String s1, String s2, String b1, String b2) {
        this.id = id;
        this.name = name;
        this.specialization = spec;
        this.shiftStart = s1;
        this.shiftEnd = s2;
        this.breakStart = b1;
        this.breakEnd = b2;
    }

    public String toCSV() {
        return id + "," + name + "," + specialization + "," + shiftStart + "," + shiftEnd + "," + breakStart + "," + breakEnd;
    }

    public static void menu() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== DOCTOR MENU =====");
            System.out.println("1. Add Doctor");
            System.out.println("2. View All");
            System.out.println("3. View Available Slots");
            System.out.println("4. Back");
            System.out.print("Enter: ");

            int ch = sc.nextInt();

            if (ch == 1) add();
            else if (ch == 2) viewAll();
            else if (ch == 3) {
                System.out.print("Enter Doctor ID: ");
                int did = sc.nextInt();
                viewAvailableSlots(did);
            } else return;
        }
    }

    public static void add() {
        Scanner sc = new Scanner(System.in);
        System.out.print("ID: "); int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Specialization: "); String spec = sc.nextLine();
        System.out.print("Shift Start (HH:MM): "); String ss = sc.nextLine();
        System.out.print("Shift End (HH:MM): "); String se = sc.nextLine();
        System.out.print("Break Start: "); String bs = sc.nextLine();
        System.out.print("Break End: "); String be = sc.nextLine();

        doctorList.add(new Doctor(id, name, spec, ss, se, bs, be));
    }

    public static void viewAll() {
        if (doctorList.isEmpty()) {
            System.out.println("No doctors found!");
            return;
        }
        for (Doctor d : doctorList) {
            System.out.println(d.id + " | " + d.name + " | " + d.specialization);
        }
    }

    public static void viewAvailableSlots(int doctorId) {
        Doctor doc = doctorList.stream().filter(d -> d.id == doctorId).findFirst().orElse(null);

        if (doc == null) {
            System.out.println("Doctor not found!");
            return;
        }

        System.out.println("Available slots for Dr. " + doc.name + ":");
        for (int hour = Integer.parseInt(doc.shiftStart.split(":")[0]); hour <= Integer.parseInt(doc.shiftEnd.split(":")[0]); hour++) {
            for (int min = 0; min < 60; min += 30) {
                String time = String.format("%02d:%02d", hour, min);
                if (EmergencyMode.isDoctorAvailable(doc, time)) {
                    boolean taken = Appointment.appointmentList.stream()
                            .anyMatch(a -> a.doctorId == doc.id && a.time.equals(time));
                    if (!taken) System.out.println(time);
                }
            }
        }
    }
}
