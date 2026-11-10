public class MyQueue {
    public class MyQueue {
        private int[] data;
        private int front;  // index of the oldest item in the queue
        private int count;  // number of items currently stored

        // Constructor: start with a default capacity of 10
        public MyQueue() {
            data = new int[10];
            front = 0;
            count = 0;
        }

        // Add an item at the back, resize first if the array is full
        public void enqueue(int value) {
            if (count == data.length) {
                resize();
            }
            int back = (front + count) % data.length;
            data[back] = value;
            count++;
        }

        // Remove and return the item at the front (first in, first out)
        public int dequeue() {
            if (isEmpty()) {
                throw new IllegalStateException("Queue is empty");
            }
            int value = data[front];
            front = (front + 1) % data.length;
            count--;
            return value;
        }

        public boolean isEmpty() {
            return count == 0;
        }

        // Returns the current number of items
        public int size() {
            return count;
        }

        // Helper: double the capacity, copying items in order from the front
        private void resize() {
            int[] bigger = new int[data.length * 2];
            for (int i = 0; i < count; i++) {
                bigger[i] = data[(front + i) % data.length];
            }
            data = bigger;
            front = 0;
        }
    }

    }
