package beasiswa;

import java.util.ArrayList;
import java.util.List;

public class SampleData {
    public static Scholarship defaultScholarship() { return defaultScholarship(3); }

    public static Scholarship defaultScholarship(int quota) {
        Scholarship s = new Scholarship("Beasiswa Prestasi Unsil 2026", quota);
        s.addRule(new MinGpaRule(3.00));
        s.addRule(new MaxIncomeRule(5_000_000));
        s.addRule(new MinSemesterRule(3));
        s.addRule(new DocumentRule());
        s.addCriterion(new GpaCriterion(0.40));
        s.addCriterion(new IncomeCriterion(0.25, 5_000_000));
        s.addCriterion(new AchievementCriterion(0.20));
        s.addCriterion(new OrganizationCriterion(0.15));
        return s;
    }

    public static List<Applicant> applicants() {
        List<Applicant> l = new ArrayList<>();
        Applicant a1 = new Applicant("A001", "Rina Maharani", "rina@mail.com", 3.85, 1_500_000, 5, 2, true);
        a1.addAchievement(new Achievement("Juara 1 Lomba Web Nasional", Achievement.Level.NASIONAL));
        Applicant a2 = new Applicant("A002", "Budi Santoso", "budi@mail.com", 3.60, 2_500_000, 5, 1, true);
        a2.addAchievement(new Achievement("Juara 2 Hackathon Regional", Achievement.Level.REGIONAL));
        Applicant a3 = new Applicant("A003", "Citra Dewi", "citra@mail.com", 3.90, 4_800_000, 7, 3, true);
        a3.addAchievement(new Achievement("Finalis ICPC Asia", Achievement.Level.INTERNASIONAL));
        Applicant a4 = new Applicant("A004", "Dimas Pratama", "dimas@mail.com", 2.80, 1_000_000, 5, 2, true);
        Applicant a5 = new Applicant("A005", "Eka Putri", "eka@mail.com", 3.50, 6_500_000, 5, 1, true);
        Applicant a6 = new Applicant("A006", "Fajar Nugraha", "fajar@mail.com", 3.70, 2_000_000, 5, 2, false);
        Applicant a7 = new Applicant("A007", "Gita Lestari", "gita@mail.com", 3.40, 3_000_000, 2, 1, true);
        Applicant a8 = new Applicant("A008", "Hana Salsabila", "hana@mail.com", 3.55, 2_200_000, 3, 2, true);
        a8.addAchievement(new Achievement("Juara Harapan Lomba Kampus", Achievement.Level.KAMPUS));
        Applicant a9 = new Applicant("A009", "Irfan Hakim", "irfan@mail.com", 3.30, 3_500_000, 4, 4, true);
        a9.addAchievement(new Achievement("Medali Perunggu Olimpiade Regional", Achievement.Level.REGIONAL));
        l.addAll(List.of(a1, a2, a3, a4, a5, a6, a7, a8, a9));
        return l;
    }
}
