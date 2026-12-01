package beasiswa;

public class MinSemesterRule implements EligibilityRule {
    private final int minSemester;
    public MinSemesterRule(int minSemester) { this.minSemester = minSemester; }
    @Override public boolean isSatisfiedBy(Applicant a) { return a.getSemester() >= minSemester; }
    @Override public String getDescription() { return "Semester minimal " + minSemester; }
}
