package beasiswa;

public class GpaCriterion extends Criterion {
    public GpaCriterion(double weight) { super("IPK", weight); }
    @Override public double normalize(Applicant a) { return a.getGpa() / 4.0 * 100.0; }
}
