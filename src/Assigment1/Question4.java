package assignment_1;

// Question 8: Find the index of a given data value (0-based); return -1 if not found
public class Q8_FindIndex {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static int findIndex(Node head, int target) {
        Node current = head;
        int index = 0;

        while (current != null) {
            if (current.data == target) {
                return index;
            }
            current = current.next;
            index++;
        }
        return -1;
    }
}
