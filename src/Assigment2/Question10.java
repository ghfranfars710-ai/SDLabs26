public class Q10_RemoveDuplicatesDLL {
    static class DNode {
        int data;
        DNode next, prev;
        DNode(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    public static DNode removeDuplicates(DNode head) {
        DNode curr = head;
        while (curr != null) {
            DNode runner = curr.next;
            while (runner != null) {
                if (runner.data == curr.data) {
                    DNode nextNode = runner.next;
                    if (runner.prev != null) runner.prev.next = runner.next;
                    if (runner.next != null) runner.next.prev = runner.prev;
                    runner = nextNode;
                } else {
                    runner = runner.next;
                }
            }
            curr = curr.next;
        }
        return head;
    }

    public static void printDLL(DNode head) {
        DNode curr = head;
        while (curr != null) {
            System.out.print(curr.data + " <-> ");
            curr = curr.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        DNode n1 = new DNode(10);
        DNode n2 = new DNode(20);
        DNode n3 = new DNode(10);
        DNode n4 = new DNode(30);
        DNode n5 = new DNode(20);

        n1.next = n2; n2.prev = n1;
        n2.next = n3; n3.prev = n2;
        n3.next = n4; n4.prev = n3;
        n4.next = n5; n5.prev = n4;

        System.out.print("Original DLL: ");
        printDLL(n1);

        DNode result = removeDuplicates(n1);
        System.out.print("After Removing Duplicates: ");
        printDLL(result);
    }
}
