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
}
