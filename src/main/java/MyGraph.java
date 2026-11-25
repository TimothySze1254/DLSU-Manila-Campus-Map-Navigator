import java.io.IOException;
import java.util.*;

public class MyGraph<V> {
    class GraphNode {
        // TODO: to store distance & other info for each node
    }

    HashMap<V,MyArrayList<V>> adjList = new HashMap<>();
    // Used to obtain the index of a given place
    MyArrayList<V> places = new MyArrayList<>();

    // Creates an edge between 2 nodes of the graph
    // Records an edge in the adjacency list
    void addEdge(V origin, V destination) {
        MyArrayList<V> nodes;
        if (!adjList.containsKey(origin)){
            // origin is not yet in the adjacency list
            nodes = new MyArrayList<>();
            places.add(origin);
        } else {
            // origin already in the adjacency list
            nodes = adjList.get(origin);
        }

        // Append a new destination to origin's list of nodes
        nodes.add(destination);
        adjList.put(origin, nodes);

        // Ensures the B -> A adjacency is also added when adding A -> B
        if (!adjList.containsKey(destination)){
            // B is not yet in the adjacency list
            nodes = new MyArrayList<>();
            places.add(destination);
        } else {
            // B already in the adjacency list
            nodes = adjList.get(destination);
        }

        // Append a new destination (A) to B's list of nodes
        nodes.add(origin);
        adjList.put(destination, nodes);
    }

    // Display the adjacency list
    void displayGraph() {
        // Display the connections of each node
        for (Map.Entry<V,MyArrayList<V>> m : adjList.entrySet()) {
            IO.println(m.getKey() + " ==> " + m.getValue());
        }
    }

    // Load the map from the text file and build the graph
    @SuppressWarnings("unchecked")
    boolean loadMap() {
        ArrayList<String[]> rawMap;
        try {
            rawMap = TextFileReader.read("map.txt");
        } catch (IOException e) {
            //IO.println("The map file could not be found or read.");
            return false;
        }

        // Build the graph 1 edge at a time
        for (String[] line : rawMap) {
            //IO.println(Arrays.toString(line));
            addEdge((V) line[0], (V) line[1]);
        }

        return true;
    }

    // Return the number of nodes in the graph
    public int size() {
        return adjList.size();
    }

    // Return the complete list of places (nodes)
    public MyArrayList<V> getPlaces() {
        return places;
    }

    // Retrieve the indices of the neighbors of a given node index
    public MyArrayList<Integer> getNeighborsOf(int nodeIdx) {
        V node = places.get(nodeIdx); // Corresponding place based on index

        MyArrayList<V> neighbors = adjList.get(node);
        MyArrayList<Integer> neighborsIdx = new MyArrayList<>();

        // Get the index of each neighbor
        for (int i = 0; i < neighbors.size(); i++) {
            int idx = places.indexOf(neighbors.get(i));
            neighborsIdx.add(idx);
        }

        return neighborsIdx;
    }

    void main() {
        MyGraph<String> map = new MyGraph<>();
        IO.println("\n--- Map Adjacency List ---");
        map.loadMap();
        IO.println();
        map.displayGraph();
    }
}