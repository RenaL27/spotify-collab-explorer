import java.util.*;
import java.io.File;
import java.io.FileNotFoundException;

// This class aims to represent the edge list of the Spotify artists.
// These edges indicate song collaborations with each other.
// We do this by reading in from the edge_list csv file in which each
// line is an edge in which it's separated by a comma. So we represent
// the edge list using a Hashmap where a name maps to a list of names in
// which the artist collaborated with.
public class Collaborations {
    HashMap<String, List<String>> hm = new HashMap<>();
    public Collaborations() {
        Artists a = new Artists();
        for (String artist: a.spotifyArtists) {
            hm.put(artist, new ArrayList<>());
        }
        try (Scanner scanner = new Scanner(new File("src/spotify_edge_list.csv"))) {
            while (scanner.hasNextLine()) {
                List<String> collaboration = getCollaborationFromLine(scanner.nextLine());
                if (hm.get(collaboration.get(0)) != null) {
                    List<String> collabedWith = hm.get(collaboration.get(0));
                    collabedWith.add(collaboration.get(1));
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        }
    }

    // Turns a line from the scanner into a List of string in which the first element
    // represents the first artist and the second element represents the second artist.
    private List<String> getCollaborationFromLine(String line) {
        String[] values = line.split(",");
        List<String> record = new ArrayList<>();
        for (String value : values) {
            record.add(value.trim());
        }
        return record;
    }

    //Method that computes Breadth-First Search from the start artist and the edge list.
    public List<List<String>> BFS(String startArtist, Collaborations c) {

        //If the artist does not exist in our data, we return an empty list.
        if (!c.hm.containsKey(startArtist)) return new ArrayList<>();
        HashSet<String> discovered = new HashSet<>();
        List<List<String>> result = new ArrayList<>();
        Queue<String> q = new LinkedList<>();
        List<String> currLevel = new ArrayList<>();

        discovered.add(startArtist);
        currLevel.add(startArtist);
        result.add(currLevel);

        // This is a level-order BFS traversal in which we keep track
        // of what nodes are discovered at each level and returned to the
        // user in a form of a list of string lists.
        while (!currLevel.isEmpty()) {
            List<String> thisLevel = new ArrayList<>();
            for (String i: currLevel) {
                q.add(i);
            }
            while (!q.isEmpty()) {
                String currArtist = q.poll();
                if (c.hm.get(currArtist) != null){
                    for (String x: c.hm.get(currArtist)){
                        if (!discovered.contains(x)) {
                            discovered.add(x);
                            thisLevel.add(x);
                        }
                    }
                }

            }
            result.add(thisLevel);
            currLevel = thisLevel;
        }
        return result;
    }

    // This method finds the shortest path from the first entered artist to the
    // second artist that the user inputted. This method returns the names of the artists
    // that lead the first artist to the second path. So this would mean several connections
    // through music collaborations.
    public List<String> findShortestPath(String firstArtist, String secondArtist) {
        if (!hm.containsKey(firstArtist) || !hm.containsKey(secondArtist)) {
            return new ArrayList<>();
        }
        Queue<String> queue = new LinkedList<>();
        Map<String, String> predecessor = new HashMap<>();
        Set<String> visited = new HashSet<>();

        queue.add(firstArtist);
        visited.add(firstArtist);

        // Keep trying to discover nodes until queue is empty.
        while (!queue.isEmpty()) {
            String current = queue.poll();

            List<String> neighbors = hm.get(current);
            if (neighbors == null) continue;

            for (String neighbor : neighbors) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    predecessor.put(neighbor, current);
                    queue.add(neighbor);

                    if (neighbor.equals(secondArtist)) {
                        // Found the target and we build the path
                        List<String> path = new LinkedList<>();
                        String step = secondArtist;
                        while (step != null) {
                            path.add(0, step);
                            step = predecessor.get(step);
                        }
                        return path;
                    }
                }
            }
        }

        return new ArrayList<>();
    }
}
