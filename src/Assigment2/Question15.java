٠public class Q15_SearchCLL {
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static boolean searchCircular(Node head, int target) {
        if (head == null) return false;
        Node curr = head;
        do {
            if (curr.data == target) {
                return true;
            }
            curr = curr.next;
        } while (curr != head);
        return false;
    }

    public static void main(String[] args) {
        Node head = new Node(10);
        Node n2 = new Node(20);
        Node n3 = new Node(30);
        head.next = n2;
        n2.next = n3;
        n3.next = head;

        System.out.println("Is 20 found? " + searchCircular(head, 20)); // true
        System.out.println("Is 99 found? " + searchCircular(head, 99)); // false
    }
}
