package beasiswa;

import java.util.*;
import java.util.function.Supplier;

/** Pengujian fungsional sederhana tanpa framework eksternal. */
public class TestRunner {
    static int pass = 0, total = 0;

    static void check(String id, String desc, Supplier<Boolean> test) {
        total++;
        boolean ok;
        try { ok = test.get(); } catch (Exception e) { ok = false; }
        if (ok) pass++;
        System.out.printf("%s | %-58s | %s%n", id, desc, ok ? "LULUS" : "GAGAL");
    }

    static <T extends Throwable> boolean throwsEx(Class<T> cls, Runnable r) {
        try { r.run(); return false; } catch (Throwable t) { return cls.isInstance(t); }
    }

    static SelectionService loaded() {
        SelectionService s = new SelectionService(SampleData.defaultScholarship());
        for (Applicant a : SampleData.applicants()) s.register(a);
        return s;
    }

    public static void main(String[] args) {
        check("T01", "Pendaftaran pelamar valid berhasil", () -> {
            SelectionService s = new SelectionService(SampleData.defaultScholarship());
            Application a = s.register(new Applicant("X1", "Uji Satu", "x1@mail.com", 3.5, IncomeRange.R500K_1JT, 4, 1, true));
            return a.getStatus() == Status.TERDAFTAR && s.getAll().size() == 1;
        });
        check("T02", "ID ganda memicu DuplicateApplicantException", () -> {
            SelectionService s = new SelectionService(SampleData.defaultScholarship());
            s.register(new Applicant("X1", "Uji", "x@mail.com", 3.5, IncomeRange.KURANG_500K, 4, 1, true));
            return throwsEx(DuplicateApplicantException.class,
                    () -> s.register(new Applicant("X1", "Lain", "y@mail.com", 3.5, IncomeRange.KURANG_500K, 4, 1, true)));
        });
        check("T03", "IPK 4.50 ditolak (InvalidDataException)", () ->
            throwsEx(InvalidDataException.class, () -> new Applicant("X2", "Uji", "x@mail.com", 4.5, IncomeRange.KURANG_500K, 4, 1, true)));
        check("T04", "Email tanpa '@' ditolak", () ->
            throwsEx(InvalidDataException.class, () -> new Applicant("X3", "Uji", "email-salah", 3.5, IncomeRange.KURANG_500K, 4, 1, true)));
        check("T05", "Verifikasi menolak IPK di bawah 3.00 (A004)", () -> {
            SelectionService s = loaded(); s.verifyAll(); return s.find("A004").getStatus() == Status.DITOLAK; });
        check("T06", "Verifikasi menolak penghasilan > Rp5 juta (A005)", () -> {
            SelectionService s = loaded(); s.verifyAll(); return s.find("A005").getStatus() == Status.DITOLAK; });
        check("T07", "Verifikasi menolak dokumen tidak lengkap (A006)", () -> {
            SelectionService s = loaded(); s.verifyAll(); return s.find("A006").getStatus() == Status.DITOLAK; });
        check("T08", "Verifikasi menolak semester < 3 (A007)", () -> {
            SelectionService s = loaded(); s.verifyAll(); return s.find("A007").getStatus() == Status.DITOLAK; });
        check("T09", "Nilai seleksi A001 = 70.50 (perhitungan berbobot)", () ->
            SampleData.defaultScholarship().calculateScore(SampleData.applicants().get(0)) == 70.50);
        check("T10", "Peringkat 1-3 = A001, A003, A008 & berstatus rekomendasi", () -> {
            SelectionService s = loaded(); s.verifyAll(); List<Application> r = s.recommend();
            return r.get(0).getApplicant().getId().equals("A001") && r.get(1).getApplicant().getId().equals("A003")
                && r.get(2).getApplicant().getId().equals("A008")
                && r.get(2).getStatus() == Status.DIREKOMENDASIKAN && r.get(3).getStatus() == Status.CADANGAN; });
        check("T11", "Jumlah penerima tidak melebihi kuota (3)", () -> {
            SelectionService s = loaded(); s.verifyAll(); s.recommend();
            return s.getAll().stream().filter(a -> a.getStatus() == Status.DIREKOMENDASIKAN).count() == 3; });
        check("T12", "Tie-break: nilai sama -> pendaftar lebih awal unggul", () -> {
            SelectionService s = new SelectionService(SampleData.defaultScholarship());
            s.register(new Applicant("P1", "Kembar Satu", "a@mail.com", 3.5, IncomeRange.R2JT_3JT, 4, 1, true));
            s.register(new Applicant("P2", "Kembar Dua", "b@mail.com", 3.5, IncomeRange.R2JT_3JT, 4, 1, true));
            s.verifyAll(); List<Application> r = s.recommend();
            return r.get(0).getApplicant().getId().equals("P1"); });
        check("T13", "Total bobot <> 1.0 memicu InvalidDataException", () -> {
            Scholarship sc = new Scholarship("Uji", 1); sc.addCriterion(new GpaCriterion(0.5));
            return throwsEx(InvalidDataException.class, () -> sc.calculateScore(SampleData.applicants().get(0))); });
        check("T14", "Polimorfisme: tiap kriteria menormalisasi berbeda", () -> {
            Applicant a = SampleData.applicants().get(0);
            Criterion g = new GpaCriterion(0.4), i = new IncomeCriterion(0.25, 5_000_000);
            return g.normalize(a) == 96.25 && i.normalize(a) == 70.0; });
        check("T15", "Pencarian ID tidak ada -> NoSuchElementException", () ->
            throwsEx(NoSuchElementException.class, () -> loaded().find("ZZZ")));
        check("T16", "Simpan & muat CSV menghasilkan data identik", () -> {
            try {
                CsvRepository repo = new CsvRepository("data/uji.csv");
                repo.saveApplicants(SampleData.applicants());
                List<Applicant> back = repo.loadApplicants();
                return back.size() == 9 && back.get(0).getGpa() == 3.85 && back.get(0).getAchievements().size() == 1;
            } catch (Exception e) { return false; } });
        check("T17", "Rule penghasilan: range 3-5jt lolos, > 5jt ditolak", () -> {
            MaxIncomeRule rule = new MaxIncomeRule(IncomeRange.R3JT_5JT);
            Applicant lolos = new Applicant("R1", "Uji", "r1@mail.com", 3.5, IncomeRange.R3JT_5JT, 4, 1, true);
            Applicant tolak = new Applicant("R2", "Uji", "r2@mail.com", 3.5, IncomeRange.DI_ATAS_5JT, 4, 1, true);
            return rule.isSatisfiedBy(lolos) && !rule.isSatisfiedBy(tolak); });
        check("T18", "Range penghasilan tidak dikenal / null ditolak", () ->
            throwsEx(InvalidDataException.class, () -> IncomeRange.fromLabel("banyak"))
            && throwsEx(InvalidDataException.class, () -> new Applicant("R3", "Uji", "r3@mail.com", 3.5, null, 4, 1, true)));
        System.out.println("\nRingkasan: " + pass + "/" + total + " skenario lulus");
    }
}
