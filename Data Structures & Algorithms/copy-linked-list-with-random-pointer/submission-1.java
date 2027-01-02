/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }

        for (Node i = head; i != null; i = i.next.next){
            Node copy = new Node(i.val);
            copy.next = i.next;
            copy.random = i.random;
            i.next = copy;
        }

        Node headCopy = head.next;
        for (Node i = head; i != null; i = i.next.next) {
            Node copy = i.next;
            copy.random = copy.random == null ? null : copy.random.next;
        }

        Node prevCopy = null;
        for (Node i = head; i != null; i = i.next) {
            Node copy = i.next;
            Node nextOriginal = i.next.next;
            i.next = nextOriginal;
            if (prevCopy == null) {
                prevCopy = copy;
                continue;
            }
            prevCopy.next = copy;
            prevCopy = copy;
        }

        return headCopy;
    }
}
