public class CircularDoublyLinkedList {

    class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
        }
    }

    Node head = null;

    // Insert First
    public void insertFirst(int data) {
        Node node = new Node(data);

        if (head == null) {
            head = node;
            node.next = node;
            node.prev = node;
        } else {
            Node temp = head;

            while (temp.next != head) {
                temp = temp.next;
            }

            node.next = head;
            node.prev = temp;
            temp.next = node;
            head.prev = node;
            head = node;
        }
    }

    // Insert Last
    public void insertLast(int data) {
        Node node = new Node(data);

        if (head == null) {
            head = node;
            node.prev = node;
            node.next = node;
        } else {
            Node temp = head;

            while (temp.next != head) {
                temp = temp.next;
            }

            node.next = head;
            node.prev = temp;
            temp.next = node;
            head.prev = node;
        }
    }

    // Insert At Position
    public void insertAtPosition(int data, int pos) {
        if (pos < 1) {
            System.out.println("Invalid position");
            return;
        }

        if (pos == 1) {
            insertFirst(data);
            return;
        }

        if (head == null) {
            System.out.println("Invalid position");
            return;
        }

        Node temp = head;
        int i = 1;

        while (i < pos - 1 && temp.next != head) {
            temp = temp.next;
            i++;
        }

        if (i != pos - 1) {
            System.out.println("Invalid position");
            return;
        }

        Node node = new Node(data);

        node.next = temp.next;
        node.prev = temp;

        temp.next.prev = node;
        temp.next = node;
    }

    // Insert After
    public void insertAfter(int key, int data) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = head;

        do {
            if (temp.data == key) {
                Node node = new Node(data);

                node.next = temp.next;
                node.prev = temp;

                temp.next.prev = node;
                temp.next = node;

                return;
            }

            temp = temp.next;

        } while (temp != head);

        System.out.println("Key not found");
    }

    // Insert Before
    public void insertBefore(int key, int data) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = head;

        do {
            if (temp.data == key) {

                if (temp == head) {
                    insertFirst(data);
                    return;
                }

                Node node = new Node(data);

                node.next = temp;
                node.prev = temp.prev;

                temp.prev.next = node;
                temp.prev = node;

                return;
            }

            temp = temp.next;

        } while (temp != head);

        System.out.println("Key not found");
    }

    // Delete First
    public void deleteFirst() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head.next == head) {
            head = null;
            return;
        }

        Node temp = head;

        while (temp.next != head) {
            temp = temp.next;
        }

        head = head.next;
        temp.next = head;
        head.prev = temp;
    }

    // Delete Last
    public void deleteLast() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head.next == head) {
            head = null;
            return;
        }

        Node temp = head;

        while (temp.next != head) {
            temp = temp.next;
        }

        temp.prev.next = head;
        head.prev = temp.prev;
    }

    // Delete At Position
    public void deleteAtPosition(int pos) {
        if (head == null || pos < 1) {
            System.out.println("Invalid position");
            return;
        }

        if (pos == 1) {
            deleteFirst();
            return;
        }

        Node temp = head;
        int count = 1;

        while (count < pos && temp.next != head) {
            temp = temp.next;
            count++;
        }

        if (count != pos) {
            System.out.println("Invalid position");
            return;
        }

        temp.prev.next = temp.next;
        temp.next.prev = temp.prev;
    }

    // Delete By Value
    public void deleteByValue(int key) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = head;

        do {
            if (temp.data == key) {

                if (temp == head) {
                    deleteFirst();
                } else {
                    temp.prev.next = temp.next;
                    temp.next.prev = temp.prev;
                }

                return;
            }

            temp = temp.next;

        } while (temp != head);

        System.out.println("Value not found");
    }

    // Display
    public void display() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = head;

        do {
            System.out.print(temp.data + " ");
            temp = temp.next;
        } while (temp != head);

        System.out.println();
    }

    // Display Reverse
    public void displayReverse() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = head.prev;

        do {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        } while (temp != head.prev);

        System.out.println();
    }

    // Main
    public static void main(String[] args) {

        CircularDoublyLinkedList list =
                new CircularDoublyLinkedList();

        list.insertFirst(5);
        list.insertLast(3);
        list.insertLast(2);
        list.insertLast(7);

        System.out.print("Original list: ");
        list.display();

        list.insertAtPosition(9, 3);
        System.out.print("After Insert At Position: ");
        list.display();

        list.insertAfter(2, 10);
        System.out.print("After Insert After: ");
        list.display();

        list.insertBefore(2, 8);
        System.out.print("After Insert Before: ");
        list.display();

        list.deleteFirst();
        System.out.print("After Delete First: ");
        list.display();

        list.deleteLast();
        System.out.print("After Delete Last: ");
        list.display();

        list.deleteAtPosition(3);
        System.out.print("After Delete At Position: ");
        list.display();

        list.deleteByValue(2);
        System.out.print("After Delete By Value: ");
        list.display();

        System.out.print("Reverse List: ");
        list.displayReverse();
    }
}