import java.io.*;
import java.util.*;

public class CsvUtils {

    private static final String DATA_FOLDER = "data/";

    public static void loadAllData() {
        loadPatients();
        loadDoctors();
        loadAppointments();
        loadBills();
    }

    public static void saveAllData() {
        savePatients();
        saveDoctors();
        saveAppointments();
        saveBills();
    }

    // ================= PATIENTS =================

    public static void loadPatients() {
        String file = DATA_FOLDER + "patients.csv";
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                Patient.patientList.add(
                    new Patient(
                        Integer.parseInt(d[0].trim()),
                        d[1].trim(),
                        Integer.parseInt(d[2].trim()),
                        d[3].trim()
                    )
                );
            }
        } catch (Exception e) {
            System.out.println("Error loading patients.csv");
        }
    }

    public static void savePatients() {
        String file = DATA_FOLDER + "patients.csv";
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            for (Patient p : Patient.patientList)
                pw.println(p.toCSV());
        } catch (Exception e) {}
    }

    // ================= DOCTORS =================

    public static void loadDoctors() {
        String file = DATA_FOLDER + "doctors.csv";
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                Doctor.doctorList.add(
                    new Doctor(
                        Integer.parseInt(d[0].trim()),
                        d[1].trim(),
                        d[2].trim(),
                        d[3].trim(),
                        d[4].trim(),
                        d[5].trim(),
                        d[6].trim()
                    )
                );
            }
        } catch (Exception e) {
            System.out.println("Error loading doctors.csv");
        }
    }

    public static void saveDoctors() {
        String file = DATA_FOLDER + "doctors.csv";
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            for (Doctor d : Doctor.doctorList)
                pw.println(d.toCSV());
        } catch (Exception e) {}
    }

    // ================= APPOINTMENTS =================

public static void loadAppointments() {
    String filePath = DATA_FOLDER + "appointments.csv";
    File f = new File(filePath);

    if (!f.exists()) {
        System.out.println("appointments.csv not found at: " + f.getAbsolutePath());
        return;
    }

    try (BufferedReader br = new BufferedReader(new FileReader(f))) {
        String line;
        int lineNo = 0;
        while ((line = br.readLine()) != null) {
            lineNo++;
            line = line.trim();
            if (line.isEmpty()) continue;                  // skip blank lines

            // handle header lines that may contain non-digit first column
            String[] parts = line.split(",");
            if (parts.length < 4) {
                System.out.println("Skipping malformed line " + lineNo + " in appointments.csv: \"" + line + "\"");
                continue;
            }

            // trim whitespace around fields
            for (int i = 0; i < parts.length; i++) parts[i] = parts[i].trim();

            // try parse numeric fields, but report precise error
            try {
                int id = Integer.parseInt(parts[0]);
                int patientId = Integer.parseInt(parts[1]);
                int doctorId = Integer.parseInt(parts[2]);
                String slot = parts[3]; // whatever format you used for date/time
                Appointment.appointmentList.add(new Appointment(id, patientId, doctorId, slot));
            } catch (NumberFormatException nfe) {
                System.out.println("Number format error at line " + lineNo + " in appointments.csv: \"" + line + "\"");
            } catch (Exception ex) {
                System.out.println("Error parsing line " + lineNo + " in appointments.csv: \"" + line + "\" -> " + ex.getMessage());
            }
        }
    } catch (IOException e) {
        System.out.println("I/O error while loading appointments.csv: " + e.getMessage());
        e.printStackTrace();
    }
}

public static void saveAppointments() {
    String file = DATA_FOLDER + "appointments.csv";
    try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
        for (Appointment a : Appointment.appointmentList)
            pw.println(a.toCSV());
    } catch (Exception e) {
        System.out.println("Error saving appointments.csv: " + e.getMessage());
        e.printStackTrace();
    }
}

    // ================= BILLS =================

    public static void loadBills() {
        String file = DATA_FOLDER + "bills.csv";
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] b = line.split(",");
                Billing.bills.add(
                    new Billing(
                        Integer.parseInt(b[0].trim()),
                        Integer.parseInt(b[1].trim()),
                        Double.parseDouble(b[2].trim())
                    )
                );
            }
        } catch (Exception e) {
            System.out.println("Error loading bills.csv");
        }
    }

    public static void saveBills() {
        String file = DATA_FOLDER + "bills.csv";
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            for (Billing b : Billing.bills)
                pw.println(b.toCSV());
        } catch (Exception e) {}
    }
}
