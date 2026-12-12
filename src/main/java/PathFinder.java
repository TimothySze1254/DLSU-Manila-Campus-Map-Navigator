import java.util.*;

public class PathFinder {

    // Finds the path with the fewest stops from start to end using BFS.
    // Returns the place indexes in order (start first, end last).
    // Returns an empty list if there is no path or an index is invalid.

    public static MyArrayList<Integer> findPath(MyGraph<?> graph,
                                                int start, int end) {
        MyArrayList<Integer> path = new MyArrayList<>();
        int n = graph.size();

        // Guard against bad indexes so we never crash
        if (start < 0 || start >= n || end < 0 || end >= n) {
            return path;
        }

        // Visited: places already queued; parent: where we came from
        boolean[] visited = new boolean[n];
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = -1;
        }

        MyQueue queue = new MyQueue();
        visited[start] = true;
        queue.enqueue(start);

        // Explore outward one hop at a time until the end is reached
        while (!queue.isEmpty() && !visited[end]) {
            int current = queue.dequeue();
            MyArrayList<Integer> neighbors = graph.getNeighborsOf(current);

            for (int i = 0; i < neighbors.size(); i++) {
                int next = neighbors.get(i);
                if (!visited[next]) {
                    visited[next] = true;
                    parent[next] = current;
                    queue.enqueue(next);
                }
            }
        }

        // If the end was never reached, there is no path
        if (!visited[end]) {
            return path;
        }

        // Follow parents from end back to start (comes out reversed)
        MyArrayList<Integer> backwards = new MyArrayList<>();
        int at = end;
        while (at != -1) {
            backwards.add(at);
            at = parent[at];
        }

        // Flip it so the path reads start -> end
        for (int i = backwards.size() - 1; i >= 0; i--) {
            path.add(backwards.get(i));
        }
        return path;
    }


    // Wrapper class to hold destination and weight of shortest path edge
    static class PathEdge {
        String target;
        double weight;

        PathEdge(String target, double weight) {
            this.target = target;
            this.weight = weight;
        }
    }

    // Wrapper class to return both distances and parent pointers
    static class DijkstraResult {
        Map<String, Double> distances;
        Map<String, String> parents;

        DijkstraResult(Map<String, Double> distances,
                       Map<String, String> parents) {
            this.distances = distances;
            this.parents = parents;
        }
    }

    // Finds the shortest distance from a starting node
    // to all other nodes in a weighted graph
    // Returns the shortest distances and the shortest path edges as hash maps

    public static DijkstraResult runDijkstra(MyGraph<String> graph,
                                             String source) {
        Map<String, Double> dist = new HashMap<>();
        Map<String, String> parent = new HashMap<>();

        // Initialize distances to infinity for all nodes
        for (String node : graph.adjList.keySet()) {
            dist.put(node, Double.MAX_VALUE);
        }
        dist.put(source, 0.0); // Add the starting node with 0 distance

        // Min-heap ordered by shortest distance
        PriorityQueue<PathEdge> pq = new PriorityQueue<>(
                Comparator.comparingDouble(e -> e.weight));
        pq.add(new PathEdge(source, 0));

        while (!pq.isEmpty()) {
            // Get the front of the queue
            PathEdge current = pq.poll();
            String u = current.target;
            double currentDist = current.weight;

            // Skip outdated entries in the queue
            // (because can't easily edit entries already in the queue)
            if (currentDist > dist.getOrDefault(u, Double.MAX_VALUE)) {
                continue;
            }

            // Relax all outgoing edges from u
            MyArrayList<MyGraph<String>.Edge> neighbors = graph.adjList.get(u);
            if (neighbors == null) continue;   // Skip if no neighbors

            for (int i = 0; i < neighbors.size(); i++) {
                String v = neighbors.get(i).target;
                double newDist = dist.get(u) + neighbors.get(i).weight;

                if (newDist < dist.getOrDefault(v, Double.MAX_VALUE)) {
                    dist.put(v, newDist);
                    parent.put(v, u);   // Record that v was reached via u
                    pq.add(new PathEdge(v, newDist));
                }
            }
        }

        return new DijkstraResult(dist, parent);
    }

    // Backtracks from destination to source using the parent map
    public static List<String> getDijkstraPath(Map<String, String> parents,
                                               String source,
                                               String destination) {
        List<String> path = new ArrayList<>();
        String current = destination;

        while (current != null) {
            path.add(current);
            if (current.equals(source)) {
                break;
            }
            current = parents.get(current);
        }

        Collections.reverse(path);

        // If the reversed path doesn't start at the source,
        // the destination is unreachable.
        if (path.isEmpty() || !path.getFirst().equals(source)) {
            return Collections.emptyList();
        }

        return path;
    }

    // Dijkstra Testing
    public static void main(String[] args) {
        MyGraph<String> map = new MyGraph<>();
        map.loadMap();
        IO.println();

        String start = "Corazon Aquino Democratic Square";
        String end = "Br. Andrew Gonzales Hall";

        PathFinder.DijkstraResult result = runDijkstra(map, start);

        IO.println("FROM " + start + " ...");
        for (Map.Entry<String, Double> m : result.distances.entrySet()) {
            IO.println("TO " + m.getKey() + " - " + m.getValue() + " meters");
        }
        IO.println("\n--- Shortest Path Edges ---");
        IO.println("STARTING AT " + start + " ...\n");
        for (Map.Entry<String, String> m : result.parents.entrySet()) {
            IO.println(m.getValue() + " -> " + m.getKey());
        }
        IO.println();

        List<String> path;
        path = getDijkstraPath(result.parents, start, end);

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
                result.distances.get(end) + " meters");
    }
}
