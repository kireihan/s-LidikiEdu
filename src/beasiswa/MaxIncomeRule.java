package beasiswa;

public class MaxIncomeRule implements EligibilityRule {
    private final long maxIncome;
    public MaxIncomeRule(long maxIncome) { this.maxIncome = maxIncome; }
    public long getMaxIncome() { return maxIncome; }
    @Override public boolean isSatisfiedBy(Applicant a) { return a.getMonthlyIncome() <= maxIncome; }
    @Override public String getDescription() { return "Penghasilan orang tua maksimal Rp" + String.format("%,d", maxIncome); }
}
