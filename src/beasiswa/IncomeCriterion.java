package beasiswa;

/** Semakin rendah range penghasilan, semakin tinggi nilainya. */
public class IncomeCriterion extends Criterion {
    private final long ceiling;
    public IncomeCriterion(double weight, long ceiling) { super("Penghasilan", weight); this.ceiling = ceiling; }
    @Override public double normalize(Applicant a) {
        double v = (1.0 - (double) a.getIncomeRange().getRepresentative() / ceiling) * 100.0;
        return Math.max(0, Math.min(100, v));
    }
}
