public class Q11_ReversePrintDLL {
    static class DNode {
        int data;
        DNode next, prev;
        DNode(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    public static void printReverse(DNode head) {
        if (head == null) return;

        DNode curr = head;
        while (curr.next != null) {
            curr = curr.next;
        }

        System.out.print("Reverse: ");
        while (curr != null) {
            System.out.print(curr.data + " <-> ");
            curr = curr.prev;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        DNode n1 = new DNode(1);
        DNode n2 = new DNode(2);
        DNode n3 = new DNode(3);
        DNode n4 = new DNode(4);

        n1.next = n2; n2.prev = n1;
        n2.next = n3; n3.prev = n2;
        n3.next = n4; n4.prev = n3;

        printReverse(n1);
    }
}
