public class Q13_InsertAtPositionCLL {
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node insertAtPosition(Node head, int data, int pos) {
        Node newNode = new Node(data);
        if (head == null) {
            newNode.next = newNode;
            return newNode;
        }

        if (pos == 0) {
            Node last = head;
            while (last.next != head) {
                last = last.next;
            }
            newNode.next = head;
            last.next = newNode;
            return newNode;
        }

        Node curr = head;
        for (int i = 0; i < pos - 1 && curr.next != head; i++) {
            curr = curr.next;
        }
        newNode.next = curr.next;
        curr.next = newNode;
        return head;
    }

    public static void printCLL(Node head) {
        if (head == null) {
            System.out.println("Empty");
            return;
        }
        Node curr = head;
        do {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        } while (curr != head);
        System.out.println("(back to head: " + head.data + ")");
    }

    public static void main(String[] args) {
        Node head = new Node(10);
        Node n2 = new Node(20);
        Node n3 = new Node(40);
        head.next = n2;
        n2.next = n3;
        n3.next = head;

        System.out.print("Original CLL: ");
        printCLL(head);

        head = insertAtPosition(head, 30, 2);
        System.out.print("After inserting 30 at pos 2: ");
        printCLL(head);
    }
}
