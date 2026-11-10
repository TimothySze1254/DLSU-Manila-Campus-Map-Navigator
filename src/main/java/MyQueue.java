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

    }
