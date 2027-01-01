package assignment_1;

// Question 5: Write a function to concatenate two linked lists
public class Q5_Concatenate {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static Node concatenate(Node head1, Node head2) {
        if (head1 == null) return head2;
        if (head2 == null) return head1;

        Node current = head1;
        while (current.next != null) {
            current = current.next;
        }
        current.next = head2;
        return head1;
    }
}
