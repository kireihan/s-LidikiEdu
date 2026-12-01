package beasiswa;

public class DocumentRule implements EligibilityRule {
    @Override public boolean isSatisfiedBy(Applicant a) { return a.isDocumentsComplete(); }
    @Override public String getDescription() { return "Dokumen persyaratan lengkap"; }
}
