package beasiswa;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    static SelectionService svc = new SelectionService(SampleData.defaultScholarship());

    public static void main(String[] args) throws IOException {
        if (args.length > 0 && args[0].equals("demo")) { demo(); return; }
        Scanner in = new Scanner(System.in);
        CsvRepository repo = new CsvRepository("data/pelamar.csv");
        while (true) {
            System.out.println("\n=== SMART SCHOLARSHIP SELECTION SYSTEM ===");
            System.out.println("1. Muat data contoh  2. Tambah pelamar  3. Verifikasi  4. Hitung & rekomendasi");
            System.out.println("5. Lihat semua       6. Simpan CSV      0. Keluar");
            System.out.print("Pilih: ");
            String c = in.nextLine().trim();
            try {
                switch (c) {
                    case "1" -> { for (Applicant a : SampleData.applicants()) tryRegister(a); }
                    case "2" -> addApplicant(in);
                    case "3" -> { svc.verifyAll(); printAll(); }
                    case "4" -> { svc.verifyAll(); printRanking(svc.recommend()); }
                    case "5" -> printAll();
                    case "6" -> { List<Applicant> l = new java.util.ArrayList<>();
                        for (Application a : svc.getAll()) l.add(a.getApplicant());
                        repo.saveApplicants(l); System.out.println("Tersimpan di data/pelamar.csv"); }
                    case "0" -> { return; }
                    default -> System.out.println("Menu tidak dikenal");
                }
            } catch (InvalidDataException | DuplicateApplicantException | NumberFormatException e) {
                System.out.println("KESALAHAN: " + e.getMessage());
            }
        }
    }

    static void tryRegister(Applicant a) {
        try { svc.register(a); } catch (DuplicateApplicantException e) { System.out.println(e.getMessage()); }
    }

    static void addApplicant(Scanner in) {
        System.out.print("ID: "); String id = in.nextLine();
        System.out.print("Nama: "); String n = in.nextLine();
        System.out.print("Email: "); String e = in.nextLine();
        System.out.print("IPK: "); double g = Double.parseDouble(in.nextLine());
        IncomeRange[] rs = IncomeRange.values();
        System.out.println("Penghasilan ortu/bulan:");
        for (int i = 0; i < rs.length; i++) System.out.println("  " + (i + 1) + ". " + rs[i].getLabel());
        System.out.print("Pilih (1-" + rs.length + "): ");
        int pick = Integer.parseInt(in.nextLine().trim());
        if (pick < 1 || pick > rs.length) throw new InvalidDataException("Pilihan penghasilan tidak valid");
        IncomeRange inc = rs[pick - 1];
        System.out.print("Semester: "); int sm = Integer.parseInt(in.nextLine());
        System.out.print("Jumlah organisasi: "); int org = Integer.parseInt(in.nextLine());
        System.out.print("Dokumen lengkap (true/false): "); boolean d = Boolean.parseBoolean(in.nextLine());
        svc.register(new Applicant(id, n, e, g, inc, sm, org, d));
        System.out.println("Pelamar terdaftar.");
    }

    static void printAll() {
        System.out.printf("%-6s %-18s %-18s %s%n", "ID", "Nama", "Status", "Alasan penolakan");
        for (Application a : svc.getAll())
            System.out.printf("%-6s %-18s %-18s %s%n", a.getApplicant().getId(), a.getApplicant().getName(),
                    a.getStatus(), a.getFailedRules().isEmpty() ? "-" : String.join("; ", a.getFailedRules()));
    }

    static void printRanking(List<Application> ranked) {
        System.out.printf("%-4s %-6s %-18s %-8s %s%n", "No", "ID", "Nama", "Nilai", "Status");
        for (Application a : ranked)
            System.out.printf("%-4d %-6s %-18s %-8.2f %s%n", a.getRank(), a.getApplicant().getId(),
                    a.getApplicant().getName(), a.getScore(), a.getStatus());
    }

    static void demo() throws IOException {
        for (Applicant a : SampleData.applicants()) svc.register(a);
        System.out.println("-- Verifikasi --");
        svc.verifyAll(); printAll();
        System.out.println("\n-- Peringkat (kuota " + svc.getScholarship().getQuota() + ") --");
        List<Application> ranked = svc.recommend();
        printRanking(ranked);
        CsvRepository repo = new CsvRepository("data/pelamar.csv");
        List<Applicant> l = new java.util.ArrayList<>();
        for (Application a : svc.getAll()) l.add(a.getApplicant());
        repo.saveApplicants(l);
        repo.saveResults(ranked, "data/hasil.csv");
        System.out.println("\nData tersimpan: data/pelamar.csv, data/hasil.csv");
    }
}
