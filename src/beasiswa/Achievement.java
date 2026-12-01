package beasiswa;

/** Prestasi pelamar beserta tingkatnya. */
public class Achievement {
    public enum Level {
        KAMPUS(10), REGIONAL(20), NASIONAL(35), INTERNASIONAL(50);
        private final int points;
        Level(int points) { this.points = points; }
        public int getPoints() { return points; }
    }

    private final String title;
    private final Level level;

    public Achievement(String title, Level level) {
        if (title == null || title.isBlank()) throw new InvalidDataException("Judul prestasi kosong");
        if (level == null) throw new InvalidDataException("Tingkat prestasi kosong");
        this.title = title;
        this.level = level;
    }
    public String getTitle() { return title; }
    public Level getLevel() { return level; }
    public int getPoints() { return level.getPoints(); }
}
