// INHERITANCE: Counselor also inherits from Person
public class Counselor extends Person {

    // ENCAPSULATION: private fields
    private String specialization;    // e.g., "Canada & Australia"
    private int yearsOfExperience;
    private int totalStudentsHandled;

    // Constructor
    public Counselor(int id, String name, String email, String phone,
                     String specialization, int yearsOfExperience) {
        super(id, name, email, phone);
        this.specialization = specialization;
        this.yearsOfExperience = yearsOfExperience;
        this.totalStudentsHandled = 0;
    }

    // ─── Getters & Setters ──────────────────────────────────────────────────
    public String getSpecialization()     { return specialization; }
    public int getYearsOfExperience()     { return yearsOfExperience; }
    public int getTotalStudentsHandled()  { return totalStudentsHandled; }

    public void setSpecialization(String s)  { this.specialization = s; }
    public void incrementStudentCount()      { this.totalStudentsHandled++; }

    // POLYMORPHISM: Override displayInfo() differently from Student
    @Override
    public void displayInfo() {
        System.out.println("┌─────────────────────────────────────────────┐");
        System.out.println("│             COUNSELOR PROFILE               │");
        System.out.println("└─────────────────────────────────────────────┘");
        System.out.println("  " + getBasicInfo());
        System.out.println("  Email           : " + getEmail());
        System.out.println("  Specialization  : " + specialization);
        System.out.println("  Experience      : " + yearsOfExperience + " years");
        System.out.println("  Students Handled: " + totalStudentsHandled);
        System.out.println("─────────────────────────────────────────────");
    }
}
