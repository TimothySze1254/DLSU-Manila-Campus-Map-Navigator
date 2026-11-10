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

         // visited: places already queued; parent: where we came from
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

    }
