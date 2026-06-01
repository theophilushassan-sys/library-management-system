package library.model;

public class DVD extends LibraryItem {
    private String director;
    private int runtimeMinutes;

    public DVD(String id, String title, String director, int runtimeMinutes, int yearPublished) {
        super(id, title, yearPublished);
        this.director = director;
        this.runtimeMinutes = runtimeMinutes;
    }

    @Override
    public String getType() {
        return "DVD";
    }

    @Override
    public int getLoanPeriodDays() {
        return 7;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Director: %s, Runtime: %dmin", director, runtimeMinutes);
    }

    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }
    public int getRuntimeMinutes() { return runtimeMinutes; }
}
