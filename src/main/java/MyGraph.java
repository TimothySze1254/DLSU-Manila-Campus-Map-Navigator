import java.io.IOException;
import java.util.*;

public class MyGraph<V> {
    class GraphNode {
        // TODO: to store distance & other info for each node
    }

    HashMap<V,ArrayList<V>> adjList = new HashMap<>();

    void addEdge(V origin, V destination) {
        ArrayList<V> nodes;
        if (!adjList.containsKey(origin)){
            nodes = new ArrayList<>(); // origin is not yet in the adjacency list
        } else {
            nodes = adjList.get(origin); // origin already in the adjacency list
        }
        nodes.add(destination); // Append a new destination to origin's list of nodes
        adjList.put(origin, nodes);

        if (!adjList.containsKey(destination)) { // Ensures the B->A adjacency is also added when adding A->B
            addEdge(destination, origin);
        }
    }

    Set<V> getNodes() {
        return adjList.keySet();
    }

    void displayGraph() {
        for (Map.Entry<V,ArrayList<V>> m : adjList.entrySet()) { // Display the connections of each node
            IO.println(m.getKey() + " ==> " + m.getValue());
        }
    }

    @SuppressWarnings("unchecked")
    void loadMap() {
        ArrayList<String[]> rawMap;
        try {
            rawMap = TextFileReader.read("map.txt"); // Load the map from the text file
        } catch (IOException e) {
            IO.println("The map file could not be found or read.");
            return;
        }

        for (String[] line : rawMap) { // Build the graph 1 edge at a time
            //IO.println(Arrays.toString(line));
            addEdge((V) line[0], (V) line[1]);
        }
    }

    void main() {
        MyGraph<String> map = new MyGraph<>();
        map.loadMap();
        IO.println();
        map.displayGraph();
    }
}