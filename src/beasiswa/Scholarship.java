package beasiswa;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Program beasiswa. Memiliki aturan & kriteria (Composition). */
public class Scholarship {
    private final String name;
    private final int quota;
    private final List<EligibilityRule> rules = new ArrayList<>();
    private final List<Criterion> criteria = new ArrayList<>();

    public Scholarship(String name, int quota) {
        if (quota <= 0) throw new InvalidDataException("Kuota harus lebih dari 0");
        this.name = name;
        this.quota = quota;
    }
    public String getName() { return name; }
    public int getQuota() { return quota; }
    public List<EligibilityRule> getRules() { return Collections.unmodifiableList(rules); }
    public List<Criterion> getCriteria() { return Collections.unmodifiableList(criteria); }
    public void addRule(EligibilityRule r) { rules.add(r); }
    public void addCriterion(Criterion c) { criteria.add(c); }

    public double totalWeight() {
        double t = 0;
        for (Criterion c : criteria) t += c.getWeight();
        return t;
    }

    /** Hitung nilai seleksi total (0-100). */
    public double calculateScore(Applicant a) {
        if (Math.abs(totalWeight() - 1.0) > 1e-9) throw new InvalidDataException("Total bobot harus 1.0, saat ini " + totalWeight());
        double s = 0;
        for (Criterion c : criteria) s += c.weightedScore(a); // dynamic dispatch
        return Math.round(s * 100.0) / 100.0;
    }
}
