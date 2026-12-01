package beasiswa;

public class OrganizationCriterion extends Criterion {
    public OrganizationCriterion(double weight) { super("Organisasi", weight); }
    @Override public double normalize(Applicant a) { return Math.min(100, a.getOrganizationCount() * 25.0); }
}
