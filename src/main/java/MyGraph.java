import java.io.IOException;
import java.util.*;

public class MyGraph<V> {

    // Wrapper class to hold edge information (destination, weight, etc.)
    class Edge {
        // TODO: to store distance & other info for each node
        V target;
        double weight;

        public Edge(V name, double weight) {
            this.target = name;
            this.weight = weight;
        }

        public String toString() {
            return target + " (" + weight + ")";
        }
    }

    HashMap<V, MyArrayList<Edge>> adjList = new HashMap<>();
    // Used to obtain the index of a given place
    MyArrayList<V> places = new MyArrayList<>();

    // Creates an edge between 2 nodes of the graph
    // Records an edge in the adjacency list
    void addEdge(V origin, V destination, double weight) {
        MyArrayList<Edge> neighbors;

        if (!adjList.containsKey(origin)){
            // origin is not yet in the adjacency list
            neighbors = new MyArrayList<>();
            places.add(origin);
        } else {
            // origin already in the adjacency list
            neighbors = adjList.get(origin);
        }

        // Create a new edge from origin to destination
        neighbors.add(new Edge(destination, weight));
        adjList.put(origin, neighbors);   // Overwrites old mapping


        // Ensures the B -> A adjacency is also added when adding A -> B
        if (!adjList.containsKey(destination)){
            // B is not yet in the adjacency list
            neighbors = new MyArrayList<>();
            places.add(destination);
        } else {
            // B already in the adjacency list
            neighbors = adjList.get(destination);
        }

        // Create a new edge from B to A
        neighbors.add(new Edge(origin, weight));
        adjList.put(destination, neighbors);
    }

    // Display the adjacency list
    void displayGraph() {
        // Display the connections of each node
        for (Map.Entry<V, MyArrayList<Edge>> m : adjList.entrySet()) {
            IO.println(String.format("%-20s   ==> %s",
                    m.getKey(), m.getValue()));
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
            addEdge((V) line[0], (V) line[1], Double.parseDouble(line[2]));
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

        MyArrayList<Edge> neighbors = adjList.get(node);
        MyArrayList<Integer> neighborsIdx = new MyArrayList<>();

        // Get the index of each neighbor
        for (int i = 0; i < neighbors.size(); i++) {
            int idx = places.indexOf(neighbors.get(i).target);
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