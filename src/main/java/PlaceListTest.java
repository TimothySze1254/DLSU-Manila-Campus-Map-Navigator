public class PlaceListTest {

    public static void main(String[] args) {
        System.out.println("--- Testing ---");

        // 1. Fill the list with places from map.txt (unsorted order)
        String[] fromMap = {
                "Corazon Aquino Democratic Square", "Velasco Hall",
                "St. Joseph Hall", "Br. Alphonsus Bloemen Hall",
                "Don Enrique T. Yuchengco Hall", "St. La Salle Hall",
                "North Gate", "Learning Commons", "Agno Gate",
                "St. Miguel Hall", "St. Mutien Marie Hall", "Gokongwei Hall",
                "Br. Andrew Gonzales Hall", "Enrique M. Razon Sports Center",
                "Br. Connon Hall", "Faculty Center"
        };
        MyArrayList<String> places = new MyArrayList<>();
        for (int i = 0; i < fromMap.length; i++) {
            places.add(fromMap[i]);
        }

        // 2. Size check (also proves add() counts each place once and
        System.out.println("\n[MyArrayList]");
        System.out.println("Expected size 16, got " + places.size());

        // 3. Linear search: found, different case/spaces, missing, empty
        System.out.println("\n[Linear Search]");
        String[] queries = {
                "Gokongwei Hall",
                "  br. andrew gonzales hall ",
                "Henry Sy Sr. Hall",
                "   "
        };
        for (int i = 0; i < queries.length; i++) {
            int index = PlaceSorter.linearSearch(places, queries[i]);
            if (index != -1) {
                System.out.println("'" + queries[i] + "' found at index "
                        + index + " -> " + places.get(index));
            } else {
                System.out.println("'" + queries[i] + "' -> place not found");
            }
        }

        // 4. Selection sort, shown as menu choice 2 would show it
        System.out.println("\n[Selection Sort]");
        PlaceSorter.printAlphabeticalList(places);

        // 5. Original list should keep its loading order
        System.out.println("\nFirst place in original list (expect "
                + "Corazon Aquino Democratic Square): " + places.get(0));

        // 6. Error handling: empty list should print a message, not crash
        System.out.println("\n[Empty List]");
        PlaceSorter.printAlphabeticalList(new MyArrayList<String>());
    }
}