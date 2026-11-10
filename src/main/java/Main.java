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
}
