package beasiswa;

/** Interface aturan kelayakan (Abstraction). */
public interface EligibilityRule {
    boolean isSatisfiedBy(Applicant a);
    String getDescription();
}
