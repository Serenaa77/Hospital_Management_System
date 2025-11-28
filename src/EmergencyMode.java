public class EmergencyMode {

    static boolean emergencyMode = false;

    public static void menu() {
        System.out.println("\n===== EMERGENCY MODE =====");
        System.out.println("1. Enable Emergency Mode");
        System.out.println("2. Disable Emergency Mode");

        java.util.Scanner sc = new java.util.Scanner(System.in);
        int ch = sc.nextInt();

        if (ch == 1) {
            emergencyMode = true;
            System.out.println("⚠ Emergency Mode ACTIVATED — All timings bypassed!");
        } else {
            emergencyMode = false;
            System.out.println("Emergency Mode OFF.");
        }
    }

    public static boolean isDoctorAvailable(Doctor d, String time) {
        if (emergencyMode) return true;

        int t = Integer.parseInt(time.replace(":", ""));
        int start = Integer.parseInt(d.shiftStart.replace(":", ""));
        int end = Integer.parseInt(d.shiftEnd.replace(":", ""));
        int bs = Integer.parseInt(d.breakStart.replace(":", ""));
        int be = Integer.parseInt(d.breakEnd.replace(":", ""));

        if (t < start || t > end) return false;
        if (t >= bs && t <= be) return false;

        return true;
    }
}
