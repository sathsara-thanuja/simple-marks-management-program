public class Mark {
    private final String subject;
    private double score;

    public Mark(String subject, double score) {
        this.subject = subject;
        setScore(score);
    }

    public String getSubject() { return subject; }
    public double getScore() { return score; }

    public void setScore(double score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score must be between 0 and 100");
        }
        this.score = score;
    }

    @Override
    public String toString() {
        return String.format("%-15s %6.2f", subject, score);
    }
}
