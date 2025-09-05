class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }

    // Reverse function
    public static Node reverse(Node head) {
        Node prev = null;
        Node curr = head;

        while (curr != null) {
            Node next = curr.next;  // save next
            curr.next = prev;       // reverse link
            prev = curr;            // move prev forward
            curr = next;            // move curr forward
        }
        return prev; // new head
    }

    // Insert at head
    public static Node insertAtHead(int data, Node head) {
        Node newNode = new Node(data);
        newNode.next = head;
        return newNode; // new head
    }

    // Insert at tail
    public static Node insertAtTail(int data, Node head) {
        Node newNode = new Node(data);
        if (head == null) {
            return newNode; // if list is empty, new node is head
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        return head; // head remains same
    }

    // Delete by value
    public static Node deleteByValue(int data, Node head) {
        if (head == null) return null; // empty list

        // If head itself holds the value
        if (head.data == data) {
            return head.next; // new head
        }

        Node temp = head;
        while (temp.next != null && temp.next.data != data) {
            temp = temp.next;
        }

        // If value found, unlink the node
        if (temp.next != null) {
            temp.next = temp.next.next;
        }

        return head; // head stays same
    }

    // Utility to print list
    public static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}

public class LinkedList {
    public static void main(String args[]) {
        // Create list: 3 -> 5 -> 7 -> 9
        Node head = new Node(3);
        head.next = new Node(5);
        head.next.next = new Node(7);
        head.next.next.next = new Node(9);

        System.out.print("Original List: ");
        Node.printList(head);

        // Insert at head
        head = Node.insertAtHead(1, head);
        System.out.print("After Inserting 1 at Head: ");
        Node.printList(head);

        // Insert at tail
        head = Node.insertAtTail(11, head);
        System.out.print("After Inserting 11 at Tail: ");
        Node.printList(head);

        // Delete node with value 7
        head = Node.deleteByValue(7, head);
        System.out.print("After Deleting 7: ");
        Node.printList(head);

        // Reverse
        head = Node.reverse(head);
        System.out.print("Reversed List: ");
        Node.printList(head);
    }
}
