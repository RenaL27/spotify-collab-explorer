import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;

public class Main {
    public static void main(String[] args) {
        // Initialize the Collaboration class, which contains the edge list and
        // methods needed to show connections between artists.
        Collaborations c = new Collaborations();

        JFrame frame = new JFrame("Spotify Artist Connection Graph Program");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Music background for the project
        BackgroundPanel mainPanel = new BackgroundPanel("src/musicbg.jpeg");
        mainPanel.setBorder(new TitledBorder(new EtchedBorder()));
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        // Credit: ASCII Art Archive
        String asciiArt = "<html><pre>" +
                "   _______       __\n" +
                "  /   ------.   / ._`_\n" +
                " |  /         ~--~    \\\n" +
                " | |             __    `.____________________ _^-----^\n" +
                " | |  I=|=======/--\\=========================| o o o |\n" +
                " \\ |  I=|=======\\__/=========================|_o_o_o_|\n" +
                "  \\|                   /                       ~    ~\n" +
                "    \\       .---.    .\n" +
                "      -----'     ~~''" +
                "</pre></html>";

        JLabel asciiLabel = new JLabel("<html>" + asciiArt + "</html>");
        asciiLabel.setFont(new Font("Monospaced", Font.PLAIN, 12));
        asciiLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        asciiLabel.setForeground(Color.BLACK);

        //User gets to enter the artist they want to see the connections of and
        //at what level in the BFS tree they want to see it.
        JLabel artists = new JLabel("♫ Enter artist you want to see connections of: ♫");
        artists.setAlignmentX(Component.LEFT_ALIGNMENT);
        artists.setHorizontalAlignment(SwingConstants.LEFT);
        JTextArea input = new JTextArea(1, 30);
        input.setLineWrap(true);
        input.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(input);
        scroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        // Connection level
        JLabel collabLevel = new JLabel("<html>♫ Enter connection level: ♫<br>");
        Integer[] options = {0, 1, 2, 3, 4, 5, 6, 7};
        JComboBox<Integer> dropdown = new JComboBox<>(options);

        // This button shows the user the names of the artists at the connection level they chose.
        JButton BFSButton = new JButton("Find out! ♫");
        BFSButton.addActionListener(e -> {
            String artistName = input.getText().trim();
            int level = (int) dropdown.getSelectedItem();

            List<List<String>> bfsResult = c.BFS(artistName, c);
            List<Integer> levelCount = new ArrayList<>();
            for (List<String> l: bfsResult){
                levelCount.add(l.size());
            }

            if (bfsResult.isEmpty() || level >= bfsResult.size()) {
                JOptionPane.showMessageDialog(frame, "No results found at that level.");
            } else {
                //Show all the names at the particular connection level
                List<String> levelArtists = bfsResult.get(level);
                String message = String.join("\n", levelArtists);
                JTextArea textArea = new JTextArea("Artists at level " + level + ":\n\n" + message);
                textArea.setLineWrap(true);
                textArea.setWrapStyleWord(true);
                textArea.setEditable(false);

                JScrollPane scrollPane = new JScrollPane(textArea);
                scrollPane.setPreferredSize(new Dimension(400, 300));

                // Shows interesting information about the artist's connections.
                // It lists how many connects are at each level.
                String textForNote = "";
                for (int i = 0; i < bfsResult.size(); i++) {
                    textForNote += "<br># of Level " + i + " connections: " + levelCount.get(i);
                }

                JLabel noteLabel = new JLabel("<html>♫ Some interesting information about the connections of the artist! ♫:" +
                        textForNote + "<html>");

                JPanel panel = new JPanel();
                panel.setLayout(new BorderLayout(10, 10));
                panel.add(scrollPane, BorderLayout.CENTER);
                panel.add(noteLabel, BorderLayout.SOUTH);

                JOptionPane.showMessageDialog(frame, panel, "BFS Result", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // UI components to ask the user to enter 2 artists to find the shortest path between them.
        JLabel shortestPathArtists = new JLabel("<html>♫ Enter 2 artists to find shortest path between them. Format: Artist1, Artist2 ♫<br>");
        JTextArea spInput = new JTextArea(1, 30);
        spInput.setLineWrap(true);
        spInput.setWrapStyleWord(true);

        JScrollPane scroll2 = new JScrollPane(spInput);
        scroll2.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        JButton shortestPathButton = new JButton("Find out! ♫");

        // This shows a new window where a graph representation of the shortest path is returned.
        shortestPathButton.addActionListener(e -> {

            // Dissect from user input the names of the first and second artists.
            String[] artistNames = spInput.getText().split(",");
            String firstArtist = artistNames[0].trim();
            String secondArtist = artistNames[1].trim();

            if (!c.hm.containsKey(firstArtist) || !c.hm.containsKey(secondArtist)) {
                JOptionPane.showMessageDialog(frame, "One or both artist names are not in the dataset.");
                return;
            }

            List<String> spArtistsPath = c.findShortestPath(firstArtist, secondArtist);

            // If there is no path between these artists, return that no path is found.
            if (spArtistsPath.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No path found.");
            } else {
                // Otherwise, show the visual represntation of the shortest path.
                Integer pathLength = spArtistsPath.size();
                JLabel j = new JLabel("Length of shortest path: " + pathLength);
                PathVisualizationPanel vizPanel = new PathVisualizationPanel(spArtistsPath);
                vizPanel.add(j);
                JScrollPane vizScroll = new JScrollPane(vizPanel);
                vizScroll.setPreferredSize(new Dimension(600, 150));
                JOptionPane.showMessageDialog(frame, vizScroll, "Shortest Path Visualization", JOptionPane.PLAIN_MESSAGE);
            }
        });

        // Add the different parts of the labels to the main panel.
        mainPanel.add(asciiLabel);
        mainPanel.add(artists);
        mainPanel.add(scroll);
        mainPanel.add(collabLevel);
        mainPanel.add(dropdown);
        mainPanel.add(BFSButton);
        mainPanel.add(shortestPathArtists);
        mainPanel.add(scroll2);
        mainPanel.add(shortestPathButton);

        // Show the frame
        frame.getContentPane().add(mainPanel);
        frame.pack();
        frame.setVisible(true);
    }
}

// The backgroundPanel class is an extension of JPanel and allows me to add an image to the background
class BackgroundPanel extends JPanel {
    private Image backgroundImage;
    public BackgroundPanel(String imagePath) {
        try {
            backgroundImage = new ImageIcon(imagePath).getImage();
        } catch (Exception e) {
            System.err.println("Image not found: " + e.getMessage());
        }
        setLayout(new BorderLayout());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
// This class creates the graph for the shortest path. Includes the
// implementation for the nodes and edges, which are represented by
// circles and text arrows.
class PathVisualizationPanel extends JPanel {
    private final List<String> path;

    public PathVisualizationPanel(List<String> path) {
        this.path = path;
        setPreferredSize(new Dimension(150 * path.size(), 150));
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (path == null || path.isEmpty()) return;

        int x = 40;
        int y = 60;
        int size = 40;
        for (int i = 0; i < path.size(); i++) {
            g.setColor(Color.GREEN);
            g.fillOval(x, y - size / 2, size, size);
            g.setColor(Color.BLACK);

            // Draw artist name below the circle
            g.drawString(path.get(i), x - 5, y + size);

            // Draw arrow to next circle
            if (i < path.size() - 1) {
                g.setColor(Color.BLACK);
                g.drawString("------>", x + size, y + 5);
            }

            x += 100;
        }

    }
}

