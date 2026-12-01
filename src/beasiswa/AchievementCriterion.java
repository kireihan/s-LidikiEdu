package beasiswa;

public class AchievementCriterion extends Criterion {
    public AchievementCriterion(double weight) { super("Prestasi", weight); }
    @Override public double normalize(Applicant a) {
        int total = 0;
        for (Achievement ac : a.getAchievements()) total += ac.getPoints();
        return Math.min(100, total);
    }
}
