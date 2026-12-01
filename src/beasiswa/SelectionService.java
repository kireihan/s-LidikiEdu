package beasiswa;

import java.util.*;

/** Logika bisnis: pendaftaran, verifikasi, penilaian, pemeringkatan, rekomendasi. */
public class SelectionService {
    private final Scholarship scholarship;
    private final Map<String, Application> applications = new LinkedHashMap<>(); // Collection (Map)
    private int counter = 0;

    public SelectionService(Scholarship scholarship) { this.scholarship = scholarship; }
    public Scholarship getScholarship() { return scholarship; }

    public Application register(Applicant a) {
        if (applications.containsKey(a.getId())) throw new DuplicateApplicantException(a.getId());
        Application app = new Application(a, scholarship, ++counter);
        applications.put(a.getId(), app);
        return app;
    }

    public Application find(String id) {
        Application app = applications.get(id);
        if (app == null) throw new NoSuchElementException("Pelamar " + id + " tidak ditemukan");
        return app;
    }

    public List<Application> getAll() { return new ArrayList<>(applications.values()); }

    /** Verifikasi kelayakan terhadap seluruh aturan. */
    public void verifyAll() {
        for (Application app : applications.values()) {
            app.getFailedRules().clear();
            for (EligibilityRule r : scholarship.getRules()) {
                if (!r.isSatisfiedBy(app.getApplicant())) app.getFailedRules().add(r.getDescription());
            }
            app.setStatus(app.getFailedRules().isEmpty() ? Status.LOLOS_VERIFIKASI : Status.DITOLAK);
        }
    }

    /** Nilai & peringkat untuk pelamar yang lolos. Tie-break: IPK tertinggi, lalu pendaftar lebih awal. */
    public List<Application> rank() {
        List<Application> eligible = new ArrayList<>();
        for (Application app : applications.values()) {
            if (app.getStatus() == Status.LOLOS_VERIFIKASI || app.getStatus() == Status.DIREKOMENDASIKAN
                    || app.getStatus() == Status.CADANGAN) {
                app.setScore(scholarship.calculateScore(app.getApplicant()));
                eligible.add(app);
            }
        }
        eligible.sort(Comparator.comparingDouble(Application::getScore).reversed()
                .thenComparing(Comparator.comparingDouble((Application x) -> x.getApplicant().getGpa()).reversed())
                .thenComparingInt(Application::getRegistrationOrder));
        int r = 1;
        for (Application app : eligible) app.setRank(r++);
        return eligible;
    }

    /** Tentukan penerima sesuai kuota; sisanya cadangan. */
    public List<Application> recommend() {
        List<Application> ranked = rank();
        for (Application app : ranked) {
            app.setStatus(app.getRank() <= scholarship.getQuota() ? Status.DIREKOMENDASIKAN : Status.CADANGAN);
        }
        return ranked;
    }
}
