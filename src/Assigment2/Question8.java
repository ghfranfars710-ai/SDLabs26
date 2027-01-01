public class Q8_FindIndexSLL {
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static int findIndex(Node head, int value) {
        Node curr = head;
        int index = 0;
        while (curr != null) {
            if (curr.data == value) {
                return index;
            }
            curr = curr.next;
            index++;
        }
        return -1;
    }

    public static void main(String[] args) {
        Node head = new Node(5);
        head.next = new Node(15);
        head.next.next = new Node(25);
        head.next.next.next = new Node(35);

        System.out.println("Index of 25: " + findIndex(head, 25)); // 2
        System.out.println("Index of 99: " + findIndex(head, 99)); // -1
    }
}