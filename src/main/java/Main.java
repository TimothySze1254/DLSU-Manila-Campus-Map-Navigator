import java.util.Scanner;

public class Main {
    private static Scanner input = new Scanner(System.in);
    private static MyGraph graph = new MyGraph();
    private static boolean mapLoaded = false;

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            showMenu();
            String choice = readLine("Enter choice: ");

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
}
