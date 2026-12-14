
class MyCircularQueue {

    private int[] queue;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    // Constructor
    public MyCircularQueue(int k) {

        queue = new int[k];

        capacity = k;

        front = 0;
        rear = 0;
        size = 0;
    }

    // Insert element at Rear
    public boolean enQueue(int value) {

        // Check whether Queue is full
        if (isFull()) {
            return false;
        }

        // Insert at Rear position
        queue[rear] = value;

        // Move Rear circularly
        rear = (rear + 1) % capacity;

        size++;

        return true;
    }

    // Remove element from Front
    public boolean deQueue() {

        // Check whether Queue is empty
        if (isEmpty()) {
            return false;
        }

        // Move Front circularly
        front = (front + 1) % capacity;

        size--;

        return true;
    }

    // Get Front element
    public int Front() {

        if (isEmpty()) {
            return -1;
        }

        return queue[front];
    }

    // Get Rear element
    public int Rear() {

        if (isEmpty()) {
            return -1;
        }

        // Previous position of Rear
        int rearIndex = (rear - 1 + capacity) % capacity;

        return queue[rearIndex];
    }

    // Check Empty
    public boolean isEmpty() {

        return size == 0;
    }

    // Check Full
    public boolean isFull() {

        return size == capacity;
    }
}
