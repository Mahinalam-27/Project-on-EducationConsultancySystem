// University class - standalone entity (no inheritance needed)
public class University {

    // ENCAPSULATION: all fields private
    private String universityName;
    private String country;
    private String course;
    private double tuitionFeeUSD;
    private double requiredGPA;
    private double requiredIELTS;
    private String ranking;   // e.g., "Top 100", "Top 500"

    // Constructor
    public University(String universityName, String country, String course,
                      double tuitionFeeUSD, double requiredGPA,
                      double requiredIELTS, String ranking) {
        this.universityName = universityName;
        this.country        = country;
        this.course         = course;
        this.tuitionFeeUSD  = tuitionFeeUSD;
        this.requiredGPA    = requiredGPA;
        this.requiredIELTS  = requiredIELTS;
        this.ranking        = ranking;
    }

    // ─── Getters ────────────────────────────────────────────────────────────
    public String getUniversityName() { return universityName; }
    public String getCountry()        { return country; }
    public String getCourse()         { return course; }
    public double getTuitionFeeUSD()  { return tuitionFeeUSD; }
    public double getRequiredGPA()    { return requiredGPA; }
    public double getRequiredIELTS()  { return requiredIELTS; }
    public String getRanking()        { return ranking; }

    // Check if a student is eligible for this university
    public boolean isEligible(Student student) {
        return student.getGpa() >= requiredGPA
            && student.getIeltsScore() >= requiredIELTS
            && student.getBudget() >= tuitionFeeUSD;
    }

    // Display university details
    public void displayInfo() {
        System.out.printf("  %-30s | %-12s | %-22s | $%-8.0f | GPA >= %.1f | IELTS >= %.1f | %s%n",
                universityName, country, course, tuitionFeeUSD,
                requiredGPA, requiredIELTS, ranking);
    }
}
