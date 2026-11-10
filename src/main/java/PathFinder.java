public class PathFinder {

    // Finds the path with the fewest stops from start to end using BFS.
    // Returns the place indexes in order (start first, end last).
    // Returns an empty list if there is no path or an index is invalid.
    public static MyArrayList<Integer> findPath(MyGraph graph,
                                                int start, int end) {
        MyArrayList<Integer> path = new MyArrayList<>();
        int n = graph.size();

        // Guard against bad indexes so we never crash
        if (start < 0 || start >= n || end < 0 || end >= n) {
            return path;
        }
}
