// INHERITANCE: Student inherits from Person
public class Student extends Person {

    // ENCAPSULATION: private fields specific to Student
    private double gpa;
    private double ieltsScore;
    private String preferredCountry;
    private double budget;
    private String courseInterest;
    private String applicationStatus;
    private String academicBackground;  // e.g., "HSC", "Bachelor"
    private String counselorNotes;

    // Constructor
    public Student(int id, String name, String email, String phone,
                   double gpa, double ieltsScore, String preferredCountry,
                   double budget, String courseInterest, String academicBackground) {
        // Call parent constructor (Person)
        super(id, name, email, phone);
        this.gpa = gpa;
        this.ieltsScore = ieltsScore;
        this.preferredCountry = preferredCountry;
        this.budget = budget;
        this.courseInterest = courseInterest;
        this.academicBackground = academicBackground;
        this.applicationStatus = "Interested";  // default status
        this.counselorNotes = "";
    }

    // ─── Getters ────────────────────────────────────────────────────────────
    public double getGpa()               { return gpa; }
    public double getIeltsScore()        { return ieltsScore; }
    public String getPreferredCountry()  { return preferredCountry; }
    public double getBudget()            { return budget; }
    public String getCourseInterest()    { return courseInterest; }
    public String getApplicationStatus() { return applicationStatus; }
    public String getAcademicBackground(){ return academicBackground; }
    public String getCounselorNotes()    { return counselorNotes; }

    // ─── Setters ────────────────────────────────────────────────────────────
    public void setGpa(double gpa)                        { this.gpa = gpa; }
    public void setIeltsScore(double score)               { this.ieltsScore = score; }
    public void setPreferredCountry(String country)       { this.preferredCountry = country; }
    public void setBudget(double budget)                  { this.budget = budget; }
    public void setCourseInterest(String course)          { this.courseInterest = course; }
    public void setApplicationStatus(String status)       { this.applicationStatus = status; }
    public void setCounselorNotes(String notes)           { this.counselorNotes = notes; }

    // POLYMORPHISM: Override abstract method from Person
    @Override
    public void displayInfo() {
        System.out.println("┌─────────────────────────────────────────────┐");
        System.out.println("│              STUDENT PROFILE                │");
        System.out.println("└─────────────────────────────────────────────┘");
        System.out.println("  " + getBasicInfo());
        System.out.println("  Email           : " + getEmail());
        System.out.println("  Academic Bg     : " + academicBackground);
        System.out.printf( "  GPA             : %.2f%n", gpa);
        System.out.printf( "  IELTS Score     : %.1f%n", ieltsScore);
        System.out.println("  Preferred Country: " + preferredCountry);
        System.out.printf( "  Budget (USD)    : $%.0f%n", budget);
        System.out.println("  Course Interest : " + courseInterest);
        System.out.println("  App Status      : " + applicationStatus);
        if (!counselorNotes.isEmpty())
            System.out.println("  Counselor Notes : " + counselorNotes);
        System.out.println("─────────────────────────────────────────────");
    }

    // Helper: classify student tier for recommendation
    public String getTier() {
        if (gpa >= 3.5 && budget >= 20000) return "PREMIUM";
        if (gpa >= 3.0 && budget >= 10000) return "STANDARD";
        return "ECONOMY";
    }
}
