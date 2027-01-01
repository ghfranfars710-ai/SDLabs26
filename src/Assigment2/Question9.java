public class Q9_RemoveAtPositionSLL {
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node removeAtPosition(Node head, int pos) {
        if (head == null || pos < 0) return head;
        if (pos == 0) return head.next;

        Node curr = head;
        for (int i = 0; curr != null && i < pos - 1; i++) {
            curr = curr.next;
        }

        if (curr == null || curr.next == null) return head;

        curr.next = curr.next.next;
        return head;
    }

    public static void printList(Node head) {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);

        System.out.print("Original: ");
        printList(head);

        head = removeAtPosition(head, 2); // حذف 30
        System.out.print("After removing at pos 2: ");
        printList(head);
    }
}
