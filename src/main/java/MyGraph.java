import java.io.IOException;
import java.util.*;

public class MyGraph<V> {
    class Node {
        // TODO: to store distance & other info for each node
        MyArrayList<V> neighbors;
        MyArrayList<Double> weight;

        public Node() {
            neighbors = new MyArrayList<>();
            weight = new MyArrayList<>();
        }
    }

    HashMap<V,Node> adjList = new HashMap<>();
    // Used to obtain the index of a given place
    MyArrayList<V> places = new MyArrayList<>();

    // Creates an edge between 2 nodes of the graph
    // Records an edge in the adjacency list using the relevant nodes
    void addEdge(V origin, V destination) {
        Node node;

        if (!adjList.containsKey(origin)){
            // origin is not yet in the adjacency list
            node = new Node();
            places.add(origin);
        } else {
            // origin already in the adjacency list
            node = adjList.get(origin);
        }

        // Append a new destination to origin's list of neighbors
        node.neighbors.add(destination);
        adjList.put(origin, node);   // Overwrites old mapping

        // Ensures the B -> A adjacency is also added when adding A -> B
        if (!adjList.containsKey(destination)){
            // B is not yet in the adjacency list
            node = new Node();
            places.add(destination);
        } else {
            // B already in the adjacency list
            node = adjList.get(destination);
        }

        // Append a new destination (A) to B's list of neighbors
        node.neighbors.add(origin);
        adjList.put(destination, node);
    }

    // Display the adjacency list
    void displayGraph() {
        // Display the connections of each node
        for (Map.Entry<V,Node> m : adjList.entrySet()) {
            IO.println(String.format("%-20s   ==> %s",
                    m.getKey(), m.getValue().neighbors));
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
        V nodeName = places.get(nodeIdx); // Corresponding place based on index

        Node node = adjList.get(nodeName);
        MyArrayList<Integer> neighborsIdx = new MyArrayList<>();

        // Get the index of each neighbor
        for (int i = 0; i < node.neighbors.size(); i++) {
            int idx = places.indexOf(node.neighbors.get(i));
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