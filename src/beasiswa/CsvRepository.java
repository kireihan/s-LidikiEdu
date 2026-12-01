package beasiswa;

import java.io.*;
import java.nio.file.*;
import java.util.*;

/** Penyimpanan data berbasis file CSV. */
public class CsvRepository {
    private final Path path;
    public CsvRepository(String file) { this.path = Paths.get(file); }

    public void saveApplicants(List<Applicant> list) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add("id,nama,email,ipk,penghasilan,semester,organisasi,dokumen,prestasi");
        for (Applicant a : list) {
            StringBuilder ach = new StringBuilder();
            for (Achievement x : a.getAchievements()) {
                if (ach.length() > 0) ach.append('|');
                ach.append(x.getTitle().replace(',', ' ').replace('|', ' ')).append(':').append(x.getLevel());
            }
            lines.add(String.join(",", a.getId(), a.getName(), a.getEmail(), String.valueOf(a.getGpa()),
                    String.valueOf(a.getMonthlyIncome()), String.valueOf(a.getSemester()),
                    String.valueOf(a.getOrganizationCount()), String.valueOf(a.isDocumentsComplete()), ach.toString()));
        }
        Files.write(path, lines);
    }

    public List<Applicant> loadApplicants() throws IOException {
        List<Applicant> result = new ArrayList<>();
        List<String> lines = Files.readAllLines(path);
        for (int i = 1; i < lines.size(); i++) {
            String[] p = lines.get(i).split(",", -1);
            Applicant a = new Applicant(p[0], p[1], p[2], Double.parseDouble(p[3]), Long.parseLong(p[4]),
                    Integer.parseInt(p[5]), Integer.parseInt(p[6]), Boolean.parseBoolean(p[7]));
            if (p.length > 8 && !p[8].isBlank()) {
                for (String s : p[8].split("\\|")) {
                    String[] kv = s.split(":");
                    a.addAchievement(new Achievement(kv[0], Achievement.Level.valueOf(kv[1])));
                }
            }
            result.add(a);
        }
        return result;
    }

    public void saveResults(List<Application> apps, String file) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add("peringkat,id,nama,nilai,status");
        for (Application a : apps) {
            lines.add(a.getRank() + "," + a.getApplicant().getId() + "," + a.getApplicant().getName() + ","
                    + a.getScore() + "," + a.getStatus());
        }
        Files.write(Paths.get(file), lines);
    }
}
