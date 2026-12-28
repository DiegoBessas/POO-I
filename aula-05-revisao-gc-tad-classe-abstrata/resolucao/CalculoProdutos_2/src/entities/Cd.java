package entities;

public class Cd extends Media {
    private String artist;
    private int numberOfTracks;

    public Cd() {
        super();
    }

    public Cd(String title, int totalTime, boolean available, String comment, String artist, int numberOfTracks) {
        super(title, totalTime, available, comment);
        this.artist = artist;
        this.numberOfTracks = numberOfTracks;
    }

    public String getArtist() { return artist; }
    public int getNumberOfTracks() { return numberOfTracks; }

    @Override
    public void printInfo() {
        super.printInfo(); // Calls the parent class method
        System.out.println("Artist: " + artist);
        System.out.println("Number of Tracks: " + numberOfTracks);
    }
}