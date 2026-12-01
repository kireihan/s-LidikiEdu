package beasiswa;

import java.util.ArrayList;
import java.util.List;

/** Pengajuan beasiswa: Aggregation ke Applicant, Association ke Scholarship. */
public class Application {
    private final Applicant applicant;
    private final Scholarship scholarship;
    private final int registrationOrder;
    private Status status = Status.TERDAFTAR;
    private double score;
    private int rank;
    private final List<String> failedRules = new ArrayList<>();

    public Application(Applicant applicant, Scholarship scholarship, int registrationOrder) {
        this.applicant = applicant;
        this.scholarship = scholarship;
        this.registrationOrder = registrationOrder;
    }
    public Applicant getApplicant() { return applicant; }
    public Scholarship getScholarship() { return scholarship; }
    public int getRegistrationOrder() { return registrationOrder; }
    public Status getStatus() { return status; }
    public double getScore() { return score; }
    public int getRank() { return rank; }
    public List<String> getFailedRules() { return failedRules; }
    public void setStatus(Status s) { this.status = s; }
    public void setScore(double s) { this.score = s; }
    public void setRank(int r) { this.rank = r; }
}
