package beasiswa;

public class MinGpaRule implements EligibilityRule {
    private final double minGpa;
    public MinGpaRule(double minGpa) { this.minGpa = minGpa; }
    @Override public boolean isSatisfiedBy(Applicant a) { return a.getGpa() >= minGpa; }
    @Override public String getDescription() { return String.format("IPK minimal %.2f", minGpa); }
}
