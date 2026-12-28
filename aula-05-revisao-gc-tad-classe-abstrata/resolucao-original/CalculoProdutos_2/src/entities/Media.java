package entities;

public class Media {
    private String title;
    private int totalTime;
    private boolean available;
    private String comment;

    public Media() {
    }

    public Media(String title, int totalTime, boolean available, String comment) {
        this.title = title;
        this.totalTime = totalTime;
        this.available = available;
        this.comment = comment;
    }

    // Getters and Setters
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public boolean getAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public int getTotalTime() { return totalTime; }
    public void setTotalTime(int totalTime) { this.totalTime = totalTime; }

    public void printInfo() {
        System.out.println("Title: " + title);
        System.out.println("Total Time: " + totalTime + " min");
        System.out.println("Available: " + (available ? "Yes" : "No"));
        System.out.println("Comment: " + comment);
    }
}