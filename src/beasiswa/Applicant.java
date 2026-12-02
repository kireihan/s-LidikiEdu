package beasiswa;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Calon penerima beasiswa. Atribut private dengan validasi (Encapsulation). */
public class Applicant extends Person {
    private double gpa;
    private IncomeRange incomeRange;
    private int semester;
    private int organizationCount;
    private boolean documentsComplete;
    private final List<Achievement> achievements = new ArrayList<>(); // Composition

    public Applicant(String id, String name, String email, double gpa, IncomeRange incomeRange,
                     int semester, int organizationCount, boolean documentsComplete) {
        super(id, name, email);
        setGpa(gpa);
        setIncomeRange(incomeRange);
        setSemester(semester);
        setOrganizationCount(organizationCount);
        this.documentsComplete = documentsComplete;
    }

    public double getGpa() { return gpa; }
    public IncomeRange getIncomeRange() { return incomeRange; }
    public int getSemester() { return semester; }
    public int getOrganizationCount() { return organizationCount; }
    public boolean isDocumentsComplete() { return documentsComplete; }
    public List<Achievement> getAchievements() { return Collections.unmodifiableList(achievements); }

    public void setGpa(double gpa) {
        if (gpa < 0.0 || gpa > 4.0) throw new InvalidDataException("IPK harus 0.00 - 4.00, diterima: " + gpa);
        this.gpa = gpa;
    }
    public void setIncomeRange(IncomeRange range) {
        if (range == null) throw new InvalidDataException("Range penghasilan harus dipilih");
        this.incomeRange = range;
    }
    public void setSemester(int semester) {
        if (semester < 1 || semester > 14) throw new InvalidDataException("Semester harus 1 - 14");
        this.semester = semester;
    }
    public void setOrganizationCount(int count) {
        if (count < 0) throw new InvalidDataException("Jumlah organisasi tidak boleh negatif");
        this.organizationCount = count;
    }
    public void setDocumentsComplete(boolean complete) { this.documentsComplete = complete; }
    public void addAchievement(Achievement a) { achievements.add(a); }

    @Override public String getRole() { return "PELAMAR"; }
}
