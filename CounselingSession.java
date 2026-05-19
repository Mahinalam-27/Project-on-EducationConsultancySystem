// CounselingSession — records each session between counselor and student
public class CounselingSession {

    // ENCAPSULATION: private fields
    private int sessionId;
    private int studentId;
    private int counselorId;
    private String sessionDate;
    private String sessionTime;
    private String notes;
    private String followUpDate;
    private boolean completed;

    // Constructor
    public CounselingSession(int sessionId, int studentId, int counselorId,
                              String sessionDate, String sessionTime, String notes,
                              String followUpDate) {
        this.sessionId    = sessionId;
        this.studentId    = studentId;
        this.counselorId  = counselorId;
        this.sessionDate  = sessionDate;
        this.sessionTime  = sessionTime;
        this.notes        = notes;
        this.followUpDate = followUpDate;
        this.completed    = false;
    }

    // ─── Getters ────────────────────────────────────────────────────────────
    public int    getSessionId()    { return sessionId; }
    public int    getStudentId()    { return studentId; }
    public int    getCounselorId()  { return counselorId; }
    public String getSessionDate()  { return sessionDate; }
    public String getSessionTime()  { return sessionTime; }
    public String getNotes()        { return notes; }
    public String getFollowUpDate() { return followUpDate; }
    public boolean isCompleted()    { return completed; }

    // ─── Setters ────────────────────────────────────────────────────────────
    public void setNotes(String notes)           { this.notes = notes; }
    public void setFollowUpDate(String date)     { this.followUpDate = date; }
    public void markCompleted()                  { this.completed = true; }

    // Display session info
    public void displayInfo(String studentName, String counselorName) {
        System.out.println("  Session ID   : " + sessionId);
        System.out.println("  Student      : " + studentName + " (ID: " + studentId + ")");
        System.out.println("  Counselor    : " + counselorName + " (ID: " + counselorId + ")");
        System.out.println("  Date & Time  : " + sessionDate + " at " + sessionTime);
        System.out.println("  Notes        : " + notes);
        System.out.println("  Follow-up    : " + followUpDate);
        System.out.println("  Status       : " + (completed ? "Completed" : "Pending"));
        System.out.println("─────────────────────────────────────────────");
    }
}
