public class Q14_DeleteAtPositionCLL {
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node deleteAtPosition(Node head, int pos) {
        if (head == null) return null;

        if (pos == 0) {
            if (head.next == head) return null; // عقدة واحدة فقط
            Node last = head;
            while (last.next != head) {
                last = last.next;
            }
            last.next = head.next;
            return head.next;
        }

        Node curr = head;
        for (int i = 0; i < pos - 1 && curr.next != head; i++) {
            curr = curr.next;
        }
        if (curr.next != head) {
            curr.next = curr.next.next;
        }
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
        Node n3 = new Node(30);
        Node n4 = new Node(40);
        head.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = head;

        System.out.print("Original CLL: ");
        printCLL(head);

        head = deleteAtPosition(head, 2); // حذف 30
        System.out.print("After deleting at pos 2: ");
        printCLL(head);
    }
}
