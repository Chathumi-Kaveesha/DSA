
public class LinkedListFIFOQueue {

    // Node class
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node front = null;
    Node rear = null;
    int count = 0;

    // Enqueue - Insert an element
    public void enqueue(int data) {
        Node newNode = new Node(data);

        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        count++;

        System.out.println(data + " added to queue");
    }

    // Dequeue - Remove an element
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }

        int data = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        count--;

        return data;
    }

    // Peek - View the front element
    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }

        return front.data;
    }

    // Check whether queue is empty
    public boolean isEmpty() {
        return front == null;
    }

    // Return queue size
    public int size() {
        return count;
    }

    // Display queue elements
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        Node current = front;

        System.out.print("Queue: ");

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }

        System.out.println();
    }

    // Main method
    public static void main(String[] args) {

        LinkedListFIFOQueue queue = new LinkedListFIFOQueue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);

        queue.display();

        System.out.println("Front element: " + queue.peek());

        System.out.println("Dequeued: " + queue.dequeue());

        queue.display();

        System.out.println("Queue size: " + queue.size());

        System.out.println("Is queue empty? " + queue.isEmpty());
    }
}
