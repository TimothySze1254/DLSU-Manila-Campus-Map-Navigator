public class MyArrayList<E> {
    private Object[] data;
    private int size;

    public MyArrayList() {
        data = new Object[10];
        size = 0;
    }

    public void add(E item) {
        if (size == data.length) {
            resize();
        }
        data[size++] = item;
        size++;
    }

    @SuppressWarnings("unchecked")
    public E get(int index) {
        checkIndex(index);
        return (E) data[index];
    }

    public void set(int index, E item) {
        checkIndex(index);
        data[index] = item;
    }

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
        return -1;
    }

    public boolean contains(E item) {
        return indexOf(item) != -1;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Bad index: " + index);
        }
    }

    private void resize() {
        Object[] bigger = new Object[data.length * 2];
        for (int i = 0; i < data.length; i++) {
            bigger[i]  = data[i];
        }
        data = bigger;
    }
}
