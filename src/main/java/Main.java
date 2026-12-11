import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner input = new Scanner(System.in);
    private static MyGraph<String> graph = new MyGraph<>();
    private static boolean mapLoaded = false;

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            showMenu();
            String choice = readLine("Enter choice: ");
            IO.println();

            // Input stream closed (e.g. Ctrl+D): leave the loop quietly
            if (choice == null) {
                break;
            }
            // Safety net so one bad action never crashes the program
            try {
                switch (choice) {
                    case "1":
                        loadMap();
                        break;
                    case "2":
                        showPlaces();
                        break;
                    case "3":
                        findPath();
                        break;
                    case "4":
                        running = false;
                        break;
                    default:
                        System.out.println("[Error] Please enter 1, 2, "
                                + "3, or 4.");
                }

            } catch (RuntimeException e) {
                System.out.println("[Error] Something went wrong: "
                        + e.getMessage());
            }
        }

        System.out.println("Goodbye!");
    }

    private static void showMenu() {
        System.out.println("\n===== CAMPUS MAP NAVIGATOR =====");
        System.out.println("1. Load the map file");
        System.out.println("2. Show all places (A-Z)");
        System.out.println("3. Find a path between 2 places");
        System.out.println("4. Quit");
    }

    // Prints a prompt and returns the trimmed line, or null if no input
    private static String readLine(String prompt) {
        System.out.print(prompt);
        if (!input.hasNextLine()) {
            return null;
        }
        return input.nextLine().trim();
    }

    // Menu choice 1: load a map into a NEW graph, so a failed load
    // does not destroy a map that was already loaded
    private static void loadMap() {
        //String filename = readLine("Enter map file name: ");
        String filename = "map.txt";

        MyGraph<String> newGraph = new MyGraph<>();
        if (!newGraph.loadMap()) {
            System.out.println("[Error] File not found or could not "
                    + "be read: " + filename);
            return;
        }
        if (newGraph.size() == 0) {
            System.out.println("[Error] The file has no valid roads.");
            return;
        }

        graph = newGraph;
        mapLoaded = true;
        System.out.println("Map loaded: " + graph.size() + " places.");
    }

    // Menu choice 2: show all places in A-Z order
    private static void showPlaces() {
        if (!mapLoaded) {
            System.out.println("[Error] No map loaded. Choose 1 first.");
            return;
        }
        PlaceSorter.printAlphabeticalList(graph.getPlaces());
    }

    // Menu choice 3: ask for two places and show the BFS path
    private static void findPath() {
        if (!mapLoaded) {
            System.out.println("[Error] No map loaded. Choose 1 first.");
            return;
        }

        MyArrayList<String> places = graph.getPlaces();

        String startName = readLine("Enter starting place: ");
        if (startName == null) {
            return;
        }
        int start = PlaceSorter.linearSearch(places, startName);
        if (start == -1) {
            System.out.println("[Error] Place not found: '"
                    + startName + "'");
            return;
        }

        String endName = readLine("Enter destination: ");
        if (endName == null) {
            return;
        }
        int end = PlaceSorter.linearSearch(places, endName);
        if (end == -1) {
            System.out.println("[Error] Place not found: '"
                    + endName + "'");
            return;
        }

        if (start == end) {
            System.out.println("You are already at " + places.get(start)
                    + " (0 stops).");
            return;
        }

        // Choose between BFS or Dijkstra (or both) to find the shortest path
        boolean valid;
        do {
            valid = true;
            IO.println("""
                    
                    Shortest path options:
                    1. BFS,  2. Dijkstra,  3. Both""");
            int choice = Integer.parseInt(IO.readln());
            IO.println();

            switch (choice) {
                case 1 -> printBFSPath(start, end);
                case 2 -> printDijkstraPath(startName, endName);
                case 3 -> {
                    printBFSPath(start, end);
                    IO.println();
                    printDijkstraPath(startName, endName);
                }
                default -> {
                    IO.println("[Error] Please enter 1, 2, or 3.");
                    valid = false;
                }
            }
        } while (!valid);
    }

    // Prints the BFS path and the number of stops
    private static void printBFSPath(int start, int end) {
        MyArrayList<String> places = graph.getPlaces();
        MyArrayList<Integer> path = PathFinder.findPath(graph, start, end);

        if (path.isEmpty()) {
            System.out.println("[Error] No path between " +
                    places.get(start) + " and " +
                    places.get(end) + ".");
            return;
        }

        String arrow = "     V      ";

        IO.println("--- BFS Shortest Path ---");
        for (int i = 0; i < path.size(); i++) {
            String place = places.get(path.get(i));

            if (i == 0) {
                IO.println(place);
                IO.println(arrow);
            } else if (i == path.size() - 1) {
                IO.println(arrow);
                IO.println(place);
            } else {
                IO.println(arrow + place);
            }
        }

        // A "stop" here is one move between places (places - 1)
        System.out.println("\nNumber of stops: " + (path.size() - 1));
    }

    // Prints the Dijkstra path and the total distance
    private static void printDijkstraPath(String startName,
                                          String endName) {
        PathFinder.DijkstraResult result =
                PathFinder.runDijkstra(graph, startName);
        List<String> path =
                PathFinder.getDijkstraPath(result.parents, startName, endName);

        if (path.isEmpty()) {
            IO.println("[Error] No path between " +
                    startName + " and " + endName + ".");
            return;
        }

        double prevDist = 0;
        String arrow = "     V      %-10s  %s";

        IO.println("--- Dijkstra Shortest Path ---");
        for (int i = 0; i < path.size(); i++) {
            String place = path.get(i);

            if (i == 0) {
                IO.println(place);
                IO.println(String.format(arrow, "", ""));
            } else if (i == path.size() - 1) {
                IO.println(String.format(arrow, "", ""));
                IO.println(place + "  (+" +
                        (result.distances.get(place) - prevDist) + " m)");
            } else {
                IO.println(String.format(arrow,
                        "(+" + (result.distances.get(place) - prevDist) + " m)",
                        place));
                prevDist = result.distances.get(place);
            }
        }

        IO.println("\nTotal Distance: " +
                result.distances.get(endName) + " meters");
    }
}
