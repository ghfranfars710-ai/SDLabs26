public class Q12_SearchDLL {
    static class DNode {
        int data;
        DNode next, prev;
        DNode(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    public static boolean searchDoubly(DNode head, int target) {
        DNode curr = head;
        while (curr != null) {
            if (curr.data == target) {
                return true;
            }
            curr = curr.next;
        }
        return false;
    }

    public static void main(String[] args) {
        DNode n1 = new DNode(10);
        DNode n2 = new DNode(20);
        DNode n3 = new DNode(30);

        n1.next = n2; n2.prev = n1;
        n2.next = n3; n3.prev = n2;

        System.out.println("Is 20 found? " + searchDoubly(n1, 20)); // true
        System.out.println("Is 50 found? " + searchDoubly(n1, 50)); // false
    }
}
