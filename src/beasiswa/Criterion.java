package beasiswa;

/** Kriteria penilaian abstrak. Setiap subclass menormalisasi nilai ke skala 0-100 (Inheritance + Polymorphism). */
public abstract class Criterion {
    private final String name;
    private final double weight; // 0..1

    protected Criterion(String name, double weight) {
        if (weight < 0 || weight > 1) throw new InvalidDataException("Bobot harus 0 - 1");
        this.name = name;
        this.weight = weight;
    }
    public String getName() { return name; }
    public double getWeight() { return weight; }

    /** Nilai ternormalisasi 0-100. */
    public abstract double normalize(Applicant a);

    public double weightedScore(Applicant a) { return normalize(a) * weight; }
}
