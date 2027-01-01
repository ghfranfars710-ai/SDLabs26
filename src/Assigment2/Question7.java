public class Q7_SearchPositionSLL {
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static int searchPosition(Node head, int target) {
        Node curr = head;
        int position = 1;
        while (curr != null) {
            if (curr.data == target) {
                return position;
            }
            curr = curr.next;
            position++;
        }
        return -1; // غير موجود
    }

    public static void main(String[] args) {
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);

        int target = 30;
        int pos = searchPosition(head, target);
        if (pos != -1) {
            System.out.println("Element " + target + " found at position: " + pos);
        } else {
            System.out.println("Element " + target + " not found.");
        }
    }
}
