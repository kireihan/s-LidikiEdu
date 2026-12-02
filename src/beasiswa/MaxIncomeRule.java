package beasiswa;

public class MaxIncomeRule implements EligibilityRule {
    private final IncomeRange maxRange;
    public MaxIncomeRule(IncomeRange maxRange) { this.maxRange = maxRange; }
    public IncomeRange getMaxRange() { return maxRange; }
    @Override public boolean isSatisfiedBy(Applicant a) { return a.getIncomeRange().compareTo(maxRange) <= 0; }
    @Override public String getDescription() { return "Penghasilan orang tua maksimal kategori " + maxRange.getLabel(); }
}
