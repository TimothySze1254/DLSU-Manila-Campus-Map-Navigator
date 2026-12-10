import java.util.Arrays;
import java.util.Objects;

public class MyArrayList<E> {
    private Object[] data;
    private int size;

    // Constructor: start with a default capacity of 10
    public MyArrayList() {
        data = new Object[10];
        size = 0;
    }

    // Add an item to the list, resize array if its getting full
    public void add(E item) {
        if (size == data.length) {
            resize();
        }
        data[size++] = item;
    }

    // Get item at specific index with bounds checking
    @SuppressWarnings("unchecked")
    public E get(int index) {
        checkIndex(index);
        return (E) data[index];
    }

    // Overwrite item at an existing index
    public void set(int index, E item) {
        checkIndex(index);
        data[index] = item;
    }

    // Find the index if an item, handles nulls safely too
    public int indexOf(E item) {
        for (int i = 0; i < size; i++) {
            if (data[i] == null) {
                if (item == null) {
                    return i;
                }
            } else if (data[i].equals(item)) {
                return i;
            }
        }
        return -1; // not found
    }

    // Quick check if item exists in the list
    public boolean contains(E item) {
        return indexOf(item) != -1;
    }

    // Returns current number of elements
    public int size() {
        return size;
    }

    // Check if list is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Helper: make sure index is valid before accessing
    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Bad index: " + index);
        }
    }

    // Helper: double the capacity when array is full
    private void resize() {
        Object[] bigger = new Object[data.length * 2];
        for (int i = 0; i < data.length; i++) {
            bigger[i]  = data[i];
        }
        data = bigger;
    }

    @Override
    public String toString() {
        Object[] cleanData = Arrays.stream(data)
                .filter(Objects::nonNull)
                .toArray(Object[]::new);

        return Arrays.toString(cleanData);
    }
}
