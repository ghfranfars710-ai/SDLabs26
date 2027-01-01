package assignment_1;

// Question 7: Search for element in singly linked list and return its position (1-based)
public class Q7_SearchPosition {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static int searchPosition(Node head, int target) {
        Node current = head;
        int position = 1;

        while (current != null) {
            if (current.data == target) {
                return position;
            }
            current = current.next;
            position++;
        }
        return -1;
    }
}
