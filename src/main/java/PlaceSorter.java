public class PlaceSorter {

    // Sorts the campus places alphabetically (A-Z) using Selection Sort
    public static void sortAlphabetical(MyArrayList<String> places) {
        if (places == null || places.size() <= 1) {
            return;
        }

        int i, j, minat;
        String min, temp;
        int length = places.size();

        for (i = 0; i < (length - 1); i++) {
            min = places.get(i);
            minat = i;

            for (j = i + 1; j < length; j++) {
                if (min.compareToIgnoreCase(places.get(j)) > 0) {
                    min = places.get(j);
                    minat = j;
                }
            }

            temp = places.get(i);
            places.set(i, places.get(minat));
            places.set(minat, temp);
        }
    }

    // Searches for a specific place name in the list (Linear Search)
    public static int linearSearch(MyArrayList<String> places, String target) {
        int i;

        if (places == null || target == null) {
            return -1;
        }

        target = target.trim();

        for (i = 0; i < places.size(); i++) {
            if (places.get(i).equalsIgnoreCase(target)) {
                return i;
            }
        }

        return -1;
    }

    // Displays all places neatly in A-Z order for Menu Option 2
    public static void printAlphabeticalList(MyArrayList<String> places) {
        if (places == null || places.isEmpty()) {
            System.out.println("[Error] No places loaded in the map.");
            return;
        }

        MyArrayList<String> copy = new MyArrayList<>();
        for (int i = 0; i < places.size(); i++) {
            copy.add(places.get(i));
        }

        // Sort the copied list using our selection sort method
        sortAlphabetical(copy);

        System.out.println("\n===== CAMPUS PLACES (A-Z) =====");
        for (int i = 0; i < copy.size(); i++) {
            System.out.println((i + 1) + ". " + copy.get(i));
        }
        System.out.println("===============================");
    }
}