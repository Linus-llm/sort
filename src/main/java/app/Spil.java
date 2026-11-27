package app;

public class Spil {
    private final double rating;
    private final String title;

    public Spil(double rating, String title) {
        this.rating = rating;
        this.title = title;
    }

    public double getRating() {
        return rating;
    }

    public String getTitle() {
        return title;
    }
}
