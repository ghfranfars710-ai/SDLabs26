public class Q5_ConcatenateLists {
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node concatenate(Node head1, Node head2) {
        if (head1 == null) return head2;
        Node curr = head1;
        while (curr.next != null) {
            curr = curr.next;
        }
        curr.next = head2;
        return head1;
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
        Node list1 = new Node(1);
        list1.next = new Node(2);
        list1.next.next = new Node(3);

        Node list2 = new Node(4);
        list2.next = new Node(5);

        System.out.print("List 1: ");
        printList(list1);
        System.out.print("List 2: ");
        printList(list2);

        Node merged = concatenate(list1, list2);
        System.out.print("Concatenated: ");
        printList(merged);
    }
}