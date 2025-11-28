import java.util.*;

public class Patient {
    public static List<Patient> patientList = new ArrayList<>();

    int id;
    String name;
    int age;
    String disease;

    public Patient(int id, String name, int age, String disease) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
    }

    public String toCSV() {
        return id + "," + name + "," + age + "," + disease;
    }

    public static void menu() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== PATIENT MENU =====");
            System.out.println("1. Add Patient");
            System.out.println("2. View All");
            System.out.println("3. Search");
            System.out.println("4. Delete");
            System.out.println("5. Back");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1: add(); break;
                case 2: viewAll(); break;
                case 3: search(); break;
                case 4: delete(); break;
                case 5: return;
            }
        }
    }

    public static void add() {
        Scanner sc = new Scanner(System.in);
        System.out.print("ID: "); int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Age: "); int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Disease: "); String dis = sc.nextLine();

        patientList.add(new Patient(id, name, age, dis));
    }

    public static void viewAll() {
        if (patientList.isEmpty()) {
            System.out.println("No patients found!");
            return;
        }
        for (Patient p : patientList) {
            System.out.println(p.id + " | " + p.name + " | " + p.age + " | " + p.disease);
        }
    }

    public static void search() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        for (Patient p : patientList) {
            if (p.id == id) {
                System.out.println("Found: " + p.id + " | " + p.name + " | " + p.age + " | " + p.disease);
                return;
            }
        }
        System.out.println("Not found!");
    }

    public static void delete() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        patientList.removeIf(p -> p.id == id);
        System.out.println("Deleted!");
    }
}
