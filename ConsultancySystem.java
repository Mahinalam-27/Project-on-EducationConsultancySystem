import java.util.ArrayList;
import java.util.Scanner;

public class ConsultancySystem {

    // ─── In-memory data stores (ArrayList) ──────────────────────────────────
    private static ArrayList<Student>           students    = new ArrayList<>();
    private static ArrayList<University>        universities = new ArrayList<>();
    private static ArrayList<CounselingSession> sessions    = new ArrayList<>();
    private static ArrayList<Payment>           payments    = new ArrayList<>();
    private static ArrayList<Counselor>         counselors  = new ArrayList<>();

    // ABSTRACTION: use interface type for the engine
    private static Recommendable engine = new RecommendationEngine();

    private static Scanner sc = new Scanner(System.in);

    // ID counters
    private static int studentCounter  = 1001;
    private static int sessionCounter  = 1;
    private static int paymentCounter  = 1;

    // ═══════════════════════════════════════════════════════════════════════
    //  MAIN
    // ═══════════════════════════════════════════════════════════════════════
    public static void main(String[] args) {
        loadSampleData();   // Pre-load demo universities and counselors
        showBanner();

        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("  Enter choice: ");
            switch (choice) {
                case 1: registerStudent();       break;
                case 2: viewStudentProfile();    break;
                case 3: recommendUniversities(); break;
                case 4: scheduleSession();       break;
                case 5: updateApplicationStatus(); break;
                case 6: managePayments();        break;
                case 7: viewAllStudents();       break;
                case 8: viewAllUniversities();   break;
                case 9: viewCounselors();        break;
                case 0: running = false; exitMessage(); break;
                default: System.out.println("  ⚠ Invalid choice. Try again.");
            }
        }
        sc.close();
    }

    // ─── MENU ───────────────────────────────────────────────────────────────
    static void showBanner() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║   EDUCATION CONSULTANCY COUNSELOR SYSTEM         ║");
        System.out.println("║   Your Gateway to Global Education               ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
        System.out.println();
    }

    static void showMenu() {
        System.out.println("\n┌─────────────────────────────────────────────┐");
        System.out.println("│              MAIN MENU                      │");
        System.out.println("├─────────────────────────────────────────────┤");
        System.out.println("│  1. Register New Student                    │");
        System.out.println("│  2. View Student Profile                    │");
        System.out.println("│  3. Recommend Universities                  │");
        System.out.println("│  4. Schedule Counseling Session             │");
        System.out.println("│  5. Update Application Status               │");
        System.out.println("│  6. Payment Records                         │");
        System.out.println("│  7. View All Students                       │");
        System.out.println("│  8. View All Universities                   │");
        System.out.println("│  9. View Counselors                         │");
        System.out.println("│  0. Exit                                    │");
        System.out.println("└─────────────────────────────────────────────┘");
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  1. REGISTER STUDENT
    // ═══════════════════════════════════════════════════════════════════════
    static void registerStudent() {
        System.out.println("\n──── REGISTER NEW STUDENT ────");

        System.out.print("  Full Name          : ");
        String name = sc.nextLine().trim();

        System.out.print("  Email              : ");
        String email = sc.nextLine().trim();

        System.out.print("  Phone              : ");
        String phone = sc.nextLine().trim();

        System.out.print("  Academic Background (HSC/Bachelor/Master): ");
        String academic = sc.nextLine().trim();

        double gpa = readDouble("  GPA (0.0 - 4.0)    : ");
        double ielts = readDouble("  IELTS Score (0-9)  : ");
        double budget = readDouble("  Budget (USD)       : $");

        System.out.print("  Preferred Country  : ");
        String country = sc.nextLine().trim();

        System.out.print("  Course Interest    : ");
        String course = sc.nextLine().trim();

        // Create Student object (ENCAPSULATION in action)
        Student s = new Student(studentCounter++, name, email, phone,
                                gpa, ielts, country, budget, course, academic);
        students.add(s);

        System.out.println("\n  ✔ Student registered successfully!");
        System.out.println("  Student ID: " + s.getId());
        System.out.println("  Tier      : " + s.getTier());
        System.out.println("  Advice    : " + RecommendationEngine.getTierAdvice(s.getTier()));
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  2. VIEW STUDENT PROFILE
    // ═══════════════════════════════════════════════════════════════════════
    static void viewStudentProfile() {
        System.out.println("\n──── VIEW STUDENT PROFILE ────");
        int id = readInt("  Enter Student ID: ");
        Student s = findStudent(id);
        if (s == null) { System.out.println("  ❌ Student not found."); return; }
        s.displayInfo();    // POLYMORPHISM: calls Student's overridden displayInfo()
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  3. RECOMMEND UNIVERSITIES
    // ═══════════════════════════════════════════════════════════════════════
    static void recommendUniversities() {
        System.out.println("\n──── UNIVERSITY RECOMMENDATIONS ────");
        int id = readInt("  Enter Student ID: ");
        Student s = findStudent(id);
        if (s == null) { System.out.println("  ❌ Student not found."); return; }

        // ABSTRACTION: calling through interface method
        ArrayList<University> recommended = engine.recommend(s, universities);
        engine.displayRecommendations(s, recommended);
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  4. SCHEDULE COUNSELING SESSION
    // ═══════════════════════════════════════════════════════════════════════
    static void scheduleSession() {
        System.out.println("\n──── SCHEDULE COUNSELING SESSION ────");

        int sId = readInt("  Enter Student ID   : ");
        Student s = findStudent(sId);
        if (s == null) { System.out.println("  ❌ Student not found."); return; }

        // Show available counselors
        System.out.println("\n  Available Counselors:");
        for (Counselor c : counselors)
            System.out.println("  [" + c.getId() + "] " + c.getName() + " - " + c.getSpecialization());

        int cId = readInt("  Enter Counselor ID  : ");
        Counselor counselor = findCounselor(cId);
        if (counselor == null) { System.out.println("  ❌ Counselor not found."); return; }

        System.out.print("  Session Date (DD/MM/YYYY): ");
        String date = sc.nextLine().trim();

        System.out.print("  Session Time (HH:MM AM/PM): ");
        String time = sc.nextLine().trim();

        System.out.print("  Session Notes : ");
        String notes = sc.nextLine().trim();

        System.out.print("  Follow-up Date (DD/MM/YYYY): ");
        String followUp = sc.nextLine().trim();

        CounselingSession session = new CounselingSession(
                sessionCounter++, sId, cId, date, time, notes, followUp);
        sessions.add(session);

        counselor.incrementStudentCount();  // track counselor's workload

        System.out.println("\n  ✔ Session scheduled successfully! Session ID: " + session.getSessionId());
        session.displayInfo(s.getName(), counselor.getName());
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  5. UPDATE APPLICATION STATUS
    // ═══════════════════════════════════════════════════════════════════════
    static void updateApplicationStatus() {
        System.out.println("\n──── UPDATE APPLICATION STATUS ────");
        int id = readInt("  Enter Student ID: ");
        Student s = findStudent(id);
        if (s == null) { System.out.println("  ❌ Student not found."); return; }

        System.out.println("\n  Current Status: " + s.getApplicationStatus());
        System.out.println("\n  Available Statuses:");
        System.out.println("  1. Interested");
        System.out.println("  2. Documents Pending");
        System.out.println("  3. Applied");
        System.out.println("  4. Offer Letter Received");
        System.out.println("  5. Visa Processing");
        System.out.println("  6. Completed");

        int choice = readInt("  Choose new status: ");
        String newStatus = "";
        switch (choice) {
            case 1: newStatus = "Interested";             break;
            case 2: newStatus = "Documents Pending";      break;
            case 3: newStatus = "Applied";                break;
            case 4: newStatus = "Offer Letter Received";  break;
            case 5: newStatus = "Visa Processing";        break;
            case 6: newStatus = "Completed";              break;
            default: System.out.println("  ❌ Invalid choice."); return;
        }

        System.out.print("  Add counselor note (optional, press Enter to skip): ");
        String note = sc.nextLine().trim();

        s.setApplicationStatus(newStatus);   // ENCAPSULATION: setter used
        if (!note.isEmpty()) s.setCounselorNotes(note);

        System.out.println("  ✔ Status updated to: " + newStatus);
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  6. PAYMENT RECORDS
    // ═══════════════════════════════════════════════════════════════════════
    static void managePayments() {
        System.out.println("\n──── PAYMENT RECORDS ────");
        System.out.println("  1. Add Payment Record");
        System.out.println("  2. View Payment Record");

        int choice = readInt("  Choose: ");

        if (choice == 1) {
            int id = readInt("  Enter Student ID: ");
            Student s = findStudent(id);
            if (s == null) { System.out.println("  ❌ Student not found."); return; }

            double reg  = readDouble("  Registration Fee ($): ");
            double app  = readDouble("  Application Fee  ($): ");
            double visa = readDouble("  Visa Service Fee ($): ");

            System.out.print("  Payment Date (DD/MM/YYYY): ");
            String date = sc.nextLine().trim();

            System.out.print("  Payment Method (Cash/Bank Transfer/Card): ");
            String method = sc.nextLine().trim();

            Payment p = new Payment(paymentCounter++, id, reg, app, visa, date, method);
            payments.add(p);

            System.out.print("  Mark as fully paid? (y/n): ");
            String ans = sc.nextLine().trim();
            if (ans.equalsIgnoreCase("y")) p.markFullyPaid();

            System.out.println("\n  ✔ Payment recorded.");
            p.displayReceipt(s.getName());

        } else if (choice == 2) {
            int id = readInt("  Enter Student ID: ");
            Student s = findStudent(id);
            if (s == null) { System.out.println("  ❌ Student not found."); return; }
            boolean found = false;
            for (Payment p : payments) {
                if (p.getStudentId() == id) {
                    p.displayReceipt(s.getName());
                    found = true;
                }
            }
            if (!found) System.out.println("  No payment records found for this student.");
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  7. VIEW ALL STUDENTS
    // ═══════════════════════════════════════════════════════════════════════
    static void viewAllStudents() {
        System.out.println("\n──── ALL REGISTERED STUDENTS ────");
        if (students.isEmpty()) {
            System.out.println("  No students registered yet.");
            return;
        }
        System.out.printf("  %-6s | %-20s | %-5s | %-5s | %-12s | %-25s%n",
                "ID", "Name", "GPA", "IELTS", "Budget", "Status");
        System.out.println("  " + "─".repeat(80));
        for (Student s : students) {
            System.out.printf("  %-6d | %-20s | %-5.2f | %-5.1f | $%-11.0f | %-25s%n",
                    s.getId(), s.getName(), s.getGpa(), s.getIeltsScore(),
                    s.getBudget(), s.getApplicationStatus());
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  8. VIEW ALL UNIVERSITIES
    // ═══════════════════════════════════════════════════════════════════════
    static void viewAllUniversities() {
        System.out.println("\n──── UNIVERSITY DATABASE ────");
        System.out.printf("  %-30s | %-12s | %-22s | %-10s | %-8s | %-8s | %s%n",
                "University", "Country", "Course", "Tuition", "Min GPA", "Min IELTS", "Ranking");
        System.out.println("  " + "─".repeat(110));
        for (University u : universities) {
            u.displayInfo();
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  9. VIEW COUNSELORS
    // ═══════════════════════════════════════════════════════════════════════
    static void viewCounselors() {
        System.out.println("\n──── COUNSELOR DIRECTORY ────");
        for (Counselor c : counselors) {
            c.displayInfo();   // POLYMORPHISM: Counselor's overridden displayInfo()
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  HELPER METHODS
    // ═══════════════════════════════════════════════════════════════════════

    // Find student by ID
    static Student findStudent(int id) {
        for (Student s : students)
            if (s.getId() == id) return s;
        return null;
    }

    // Find counselor by ID
    static Counselor findCounselor(int id) {
        for (Counselor c : counselors)
            if (c.getId() == id) return c;
        return null;
    }

    // Read integer safely
    static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int val = Integer.parseInt(sc.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.println("  ⚠ Please enter a valid number.");
            }
        }
    }

    // Read double safely
    static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double val = Double.parseDouble(sc.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.println("  ⚠ Please enter a valid number.");
            }
        }
    }

    static void exitMessage() {
        System.out.println("\n  Thank you for using Education Consultancy System.");
        System.out.println("  Empowering Students. Building Futures.\n");
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  SAMPLE DATA LOADER
    // ═══════════════════════════════════════════════════════════════════════
    static void loadSampleData() {

        // ── Counselors ──────────────────────────────────────────────────────
        counselors.add(new Counselor(101, "Dr. Rahima Begum", "rahima@consultancy.com",
                "01711-111111", "Canada & Australia", 8));
        counselors.add(new Counselor(102, "Mr. Tanvir Ahmed", "tanvir@consultancy.com",
                "01722-222222", "Malaysia & Turkey", 5));
        counselors.add(new Counselor(103, "Ms. Nadia Islam", "nadia@consultancy.com",
                "01733-333333", "UK & Europe", 6));

        // ── Universities ────────────────────────────────────────────────────
        // Canada
        universities.add(new University("University of Windsor",     "Canada",    "Computer Science",    18000, 3.2, 6.5, "Top 500"));
        universities.add(new University("Toronto Metropolitan Univ.", "Canada",    "Business Analytics",  22000, 3.5, 6.5, "Top 300"));
        universities.add(new University("University of Manitoba",     "Canada",    "Engineering",         16000, 3.0, 6.0, "Top 500"));

        // Australia
        universities.add(new University("Deakin University",          "Australia", "Information Tech",    19000, 3.0, 6.0, "Top 400"));
        universities.add(new University("Western Sydney University",   "Australia", "Nursing",             17000, 2.8, 6.5, "Top 500"));
        universities.add(new University("University of Melbourne",     "Australia", "Data Science",        30000, 3.7, 7.0, "Top 50"));

        // Malaysia
        universities.add(new University("Monash University Malaysia",  "Malaysia",  "Computer Science",   12000, 2.8, 6.0, "Top 300"));
        universities.add(new University("Taylor's University",         "Malaysia",  "Business",            9000, 2.5, 5.5, "Top 500"));
        universities.add(new University("INTI International Univ.",    "Malaysia",  "Engineering",         8000, 2.5, 5.5, "Top 500"));

        // Turkey
        universities.add(new University("Istanbul Technical Univ.",    "Turkey",    "Civil Engineering",   5000, 2.8, 5.5, "Top 500"));
        universities.add(new University("Ankara Yildirim Univ.",       "Turkey",    "Medicine",            7000, 3.0, 5.0, "Top 500"));

        // UK
        universities.add(new University("University of East London",   "UK",        "MSc Data Science",   18000, 3.2, 6.0, "Top 500"));
        universities.add(new University("Coventry University",         "UK",        "MBA",                 16000, 3.0, 6.5, "Top 500"));

        // China / Affordable
        universities.add(new University("Wuhan University",            "China",     "MBBS",                5000, 2.5, 0.0, "Top 500"));
        universities.add(new University("Huazhong Univ. of Sci & Tech","China",     "Engineering",         4000, 2.5, 0.0, "Top 500"));
    }
}
