import java.util.*;

public class Appointment {
    public static List<Appointment> appointmentList = new ArrayList<>();

    int id;
    int doctorId;
    int patientId;
    String time;

    public Appointment(int id, int d, int p, String t) {
        this.id = id;
        this.doctorId = d;
        this.patientId = p;
        this.time = t;
    }

    public String toCSV() {
        return id + "," + doctorId + "," + patientId + "," + time;
    }

    public static void menu() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Appointment ID: "); int id = sc.nextInt();
        System.out.print("Doctor ID: "); int did = sc.nextInt();
        System.out.print("Patient ID: "); int pid = sc.nextInt();
        sc.nextLine();
        System.out.print("Time (HH:MM): "); String time = sc.nextLine();

        Doctor doc = Doctor.doctorList.stream().filter(d -> d.id == did).findFirst().orElse(null);
        if (doc == null) { System.out.println("Doctor not found!"); return; }

        if (!EmergencyMode.emergencyMode && !EmergencyMode.isDoctorAvailable(doc, time)) {
            System.out.println("Doctor unavailable at that time!"); return;
        }

        appointmentList.add(new Appointment(id, did, pid, time));
        System.out.println("Appointment booked!");
    }

    public static void viewAllAppointments() {
        if (appointmentList.isEmpty()) {
            System.out.println("No appointments found!");
            return;
        }
        for (Appointment a : appointmentList) {
            Patient p = Patient.patientList.stream().filter(pt -> pt.id == a.patientId).findFirst().orElse(null);
            Doctor d = Doctor.doctorList.stream().filter(dt -> dt.id == a.doctorId).findFirst().orElse(null);
            System.out.println("Appointment ID: " + a.id 
                + " | Patient: " + (p != null ? p.name : "Unknown") 
                + " | Doctor: " + (d != null ? d.name : "Unknown") 
                + " | Time: " + a.time);
        }
    }
}
