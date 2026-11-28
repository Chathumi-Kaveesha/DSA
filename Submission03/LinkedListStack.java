
public class LinkedListStack {

    // Node class
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node top = null;
    int count = 0;

    // Push - Insert an element
    public void push(int data) {
        Node newNode = new Node(data);

        newNode.next = top;
        top = newNode;

        count++;

        System.out.println(data + " pushed into stack");
    }

    // Pop - Remove the top element
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }

        int data = top.data;
        top = top.next;

        count--;

        return data;
    }

    // Peek - View the top element
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }

        return top.data;
    }

    // Check whether stack is empty
    public boolean isEmpty() {
        return top == null;
    }

    // Return stack size
    public int size() {
        return count;
    }

    // Display stack elements
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }

        Node current = top;

        System.out.print("Stack: ");

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }

        System.out.println();
    }

    // Main method
    public static void main(String[] args) {

        LinkedListStack stack = new LinkedListStack();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        stack.display();

        System.out.println("Top element: " + stack.peek());

        System.out.println("Popped: " + stack.pop());

        stack.display();

        System.out.println("Stack size: " + stack.size());

        System.out.println("Is stack empty? " + stack.isEmpty());
    }
}
