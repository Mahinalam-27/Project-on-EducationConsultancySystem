// Payment — tracks all fees collected from a student
public class Payment {

    // ENCAPSULATION: private fields
    private int paymentId;
    private int studentId;
    private double registrationFee;
    private double applicationFee;
    private double visaServiceFee;
    private String paymentDate;
    private String paymentMethod;  // "Cash", "Bank Transfer", etc.
    private boolean isFullyPaid;

    // Constructor
    public Payment(int paymentId, int studentId, double registrationFee,
                   double applicationFee, double visaServiceFee,
                   String paymentDate, String paymentMethod) {
        this.paymentId       = paymentId;
        this.studentId       = studentId;
        this.registrationFee = registrationFee;
        this.applicationFee  = applicationFee;
        this.visaServiceFee  = visaServiceFee;
        this.paymentDate     = paymentDate;
        this.paymentMethod   = paymentMethod;
        this.isFullyPaid     = false;
    }

    // ─── Getters ────────────────────────────────────────────────────────────
    public int    getPaymentId()       { return paymentId; }
    public int    getStudentId()       { return studentId; }
    public double getRegistrationFee() { return registrationFee; }
    public double getApplicationFee()  { return applicationFee; }
    public double getVisaServiceFee()  { return visaServiceFee; }
    public String getPaymentDate()     { return paymentDate; }
    public String getPaymentMethod()   { return paymentMethod; }
    public boolean isFullyPaid()       { return isFullyPaid; }

    // ─── Setters ────────────────────────────────────────────────────────────
    public void setRegistrationFee(double fee) { this.registrationFee = fee; }
    public void setApplicationFee(double fee)  { this.applicationFee = fee; }
    public void setVisaServiceFee(double fee)  { this.visaServiceFee = fee; }
    public void markFullyPaid()                { this.isFullyPaid = true; }

    // Calculate total amount
    public double getTotalAmount() {
        return registrationFee + applicationFee + visaServiceFee;
    }

    // Display payment receipt
    public void displayReceipt(String studentName) {
        System.out.println("┌─────────────────────────────────────────────┐");
        System.out.println("│              PAYMENT RECEIPT                │");
        System.out.println("└─────────────────────────────────────────────┘");
        System.out.println("  Payment ID       : " + paymentId);
        System.out.println("  Student          : " + studentName + " (ID: " + studentId + ")");
        System.out.println("  Payment Date     : " + paymentDate);
        System.out.println("  Payment Method   : " + paymentMethod);
        System.out.printf( "  Registration Fee : $%.2f%n", registrationFee);
        System.out.printf( "  Application Fee  : $%.2f%n", applicationFee);
        System.out.printf( "  Visa Service Fee : $%.2f%n", visaServiceFee);
        System.out.println("  ─────────────────────────────────────");
        System.out.printf( "  TOTAL            : $%.2f%n", getTotalAmount());
        System.out.println("  Status           : " + (isFullyPaid ? "PAID" : "PENDING"));
        System.out.println("─────────────────────────────────────────────");
    }
}
