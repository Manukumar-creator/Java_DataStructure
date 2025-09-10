package Data_Structure;

public class DoublyLinkedList {
    // Node class
    class Node1 {
        int data;
        Node1 prev;
        Node1 next;

        Node1(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    Node1 head; // head of list

    // Append node at the end
    public void append(int data) {
        Node1 newnode = new Node1(data);
        if (head == null) {
            head = newnode;
            return;
        }
        Node1 current = head;
        while (current.next != null) {
            current = current.next; // go to last node
        }
        current.next = newnode;
        newnode.prev = current; // to set backward link
    }

    // Display list from head to tail
    public void displayForward() {
        Node1 current = head;
        System.out.print("Forward: ");
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }
        System.out.println("null");
    }

    // Display list from tail to head
    public void displayBackward() {
        Node1 current = head;

        // go to tail
        while (current != null && current.next != null) {
            current = current.next;
        }

        System.out.print("Backward: ");
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.prev; // point previous node
        }
        System.out.println("null");
    }

    // Main method to test
    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();

        dll.append(10);
        dll.append(20);
        dll.append(30);

        dll.displayForward();
        dll.displayBackward();
    }
}
