package entities;

public class Dvd extends Media {
    private String director;

    public Dvd() {
        super();
    }

    public Dvd(String title, int totalTime, boolean available, String comment, String director) {
        super(title, totalTime, available, comment);
        this.director = director;
    }

    public String getDirector() { return director; }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Director: " + director);
    }
}