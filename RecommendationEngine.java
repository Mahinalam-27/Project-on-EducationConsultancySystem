import java.util.ArrayList;

// ABSTRACTION: Interface defines the contract for any recommendation engine
interface Recommendable {
    ArrayList<University> recommend(Student student, ArrayList<University> allUniversities);
    void displayRecommendations(Student student, ArrayList<University> universities);
}

// Concrete implementation of the recommendation engine
// POLYMORPHISM: implements Recommendable interface
public class RecommendationEngine implements Recommendable {

    // Core recommendation logic using student profile
    @Override
    public ArrayList<University> recommend(Student student, ArrayList<University> allUniversities) {
        ArrayList<University> recommended = new ArrayList<>();

        for (University uni : allUniversities) {
            // Check eligibility: GPA, IELTS, and budget must meet requirements
            if (uni.isEligible(student)) {
                // Extra filter: match preferred country if student specified one
                String preferred = student.getPreferredCountry().toLowerCase();
                if (preferred.equals("any") || preferred.equals("")
                        || uni.getCountry().toLowerCase().contains(preferred)) {
                    recommended.add(uni);
                }
            }
        }

        // If no country-match found, relax country filter and show all eligible
        if (recommended.isEmpty()) {
            System.out.println("\n  [Note] No matches for preferred country. Showing all eligible universities.");
            for (University uni : allUniversities) {
                if (uni.isEligible(student)) {
                    recommended.add(uni);
                }
            }
        }

        return recommended;
    }

    @Override
    public void displayRecommendations(Student student, ArrayList<University> universities) {
        System.out.println("\n╔═════════════════════════════════════════════╗");
        System.out.println("║       UNIVERSITY RECOMMENDATIONS            ║");
        System.out.println("╚═════════════════════════════════════════════╝");
        System.out.println("  Student  : " + student.getName());
        System.out.printf( "  GPA      : %.2f  |  IELTS: %.1f  |  Budget: $%.0f%n",
                student.getGpa(), student.getIeltsScore(), student.getBudget());
        System.out.println("  Tier     : " + student.getTier());
        System.out.println();

        if (universities.isEmpty()) {
            System.out.println("  ❌ No suitable universities found.");
            System.out.println("  Suggestion: Improve IELTS score or increase budget.");
        } else {
            System.out.printf("  %-30s | %-12s | %-22s | %-10s | %-8s | %-8s | %s%n",
                    "University", "Country", "Course", "Tuition", "Min GPA", "Min IELTS", "Ranking");
            System.out.println("  " + "─".repeat(110));
            for (University uni : universities) {
                uni.displayInfo();
            }
        }
        System.out.println();
    }

    // Static helper: give tier-based advice (POLYMORPHISM via static method overloading-like behavior)
    public static String getTierAdvice(String tier) {
        switch (tier) {
            case "PREMIUM":
                return "You qualify for top universities in Canada, Australia, and the UK!";
            case "STANDARD":
                return "Great options available in Malaysia, Turkey, and Eastern Europe.";
            default:
                return "Affordable quality education available in China, India, and Bangladesh.";
        }
    }
}
