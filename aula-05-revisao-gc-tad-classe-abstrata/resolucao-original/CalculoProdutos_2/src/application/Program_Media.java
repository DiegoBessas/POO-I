package application;

import entities.Media;
import entities.Cd;
import entities.Dvd;
import java.util.*;

public class Program_Media { 
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        List<Media> mediaList = new ArrayList<>();

        System.out.print("Enter the number of media items: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("Media #" + i + " data:");
            System.out.print("Type (1 - CD / 2 - DVD): ");
            int type = sc.nextInt();
            
            sc.nextLine(); // Clear buffer
            System.out.print("Title: ");
            String title = sc.nextLine();
            System.out.print("Total time (min): ");
            int time = sc.nextInt();
            System.out.print("Available (true/false): ");
            boolean available = sc.nextBoolean();
            sc.nextLine(); // Clear buffer
            System.out.print("Comment: ");
            String comment = sc.nextLine();

            if (type == 1) {
                System.out.print("Artist: ");
                String artist = sc.nextLine();
                System.out.print("Number of tracks: ");
                int numberOfTracks = sc.nextInt();
                mediaList.add(new Cd(title, time, available, comment, artist, numberOfTracks));
            } else {
                System.out.print("Director: ");
                String director = sc.nextLine();
                mediaList.add(new Dvd(title, time, available, comment, director));
            }
        }

        System.out.println("\nMEDIA REPORT:");
        for (Media m : mediaList) {
            m.printInfo(); 
            System.out.println("-------------------------");
        }

        sc.close();
    }
}