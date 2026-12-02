package beasiswa;

/** Kategori penghasilan orang tua per bulan. Urutan enum = urutan dari terkecil ke terbesar. */
public enum IncomeRange {
    KURANG_500K("< Rp500.000",               250_000),
    R500K_1JT  ("Rp500.000 - Rp1.000.000",   750_000),
    R1JT_2JT   ("Rp1.000.000 - Rp2.000.000", 1_500_000),
    R2JT_3JT   ("Rp2.000.000 - Rp3.000.000", 2_500_000),
    R3JT_5JT   ("Rp3.000.000 - Rp5.000.000", 4_000_000),
    DI_ATAS_5JT("> Rp5.000.000",             6_500_000);

    private final String label;
    private final long representative; // nilai perwakilan untuk perhitungan skor

    IncomeRange(String label, long representative) {
        this.label = label;
        this.representative = representative;
    }

    public String getLabel() { return label; }
    public long getRepresentative() { return representative; }

    /** Cari range dari label (dipakai saat input web / CSV). */
    public static IncomeRange fromLabel(String text) {
        String t = text == null ? "" : text.trim();
        for (IncomeRange r : values()) {
            if (r.label.equalsIgnoreCase(t) || r.name().equalsIgnoreCase(t)) return r;
        }
        throw new InvalidDataException("Range penghasilan tidak dikenal: " + text);
    }

    @Override public String toString() { return label; }
}
