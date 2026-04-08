import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

//This class reads in from artists.csv, which is a csv file of Spotify artist names.

public class Artists {
    //We create a Hashset of strings to represent the spotify artists.
    HashSet<String> spotifyArtists = new HashSet<>();

    //Initializes a scanner to read the lines of the CSV and add the artist to the hashset.
    public Artists() {
        try (Scanner scanner = new Scanner(new File("src/artists.csv"))) {
            while (scanner.hasNextLine()) {
                spotifyArtists.add(getRecordFromLine(scanner.nextLine()));
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        }
    }

    //This method extracts the name from each line.
    private String getRecordFromLine(String line) {
        String[] values = line.split(",");
        List<String> record = new ArrayList<>();
        for (String value : values) {
            record.add(value.trim());
        }
        return record.get(0);
    }
}
