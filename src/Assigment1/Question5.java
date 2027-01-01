package assignment_1;

// Question 9: Remove at specific position (1-based) from singly linked list
public class Q9_RemoveAtPosition {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static Node removeAtPosition(Node head, int position) {
        if (head == null || position < 1) {
            return head;
        }

        if (position == 1) {
            return head.next;
        }

        Node current = head;
        int index = 1;
        while (current != null && index < position - 1) {
            current = current.next;
            index++;
        }

        if (current != null && current.next != null) {
            current.next = current.next.next;
        }

        return head;
    }
}
