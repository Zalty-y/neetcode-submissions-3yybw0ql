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

        Map<Node, Integer> nodeToIndex = new HashMap<>();
        Map<Integer, Node> indexToNodeCopy = new HashMap<>();
        Map<Integer, Integer> indexToRandomIndex = new HashMap<>();
        
        Node copy = new Node(head.val);
        indexToNodeCopy.put(0, copy);
        nodeToIndex.put(head, 0);
        Node original = head.next;

        int i = 1;
        while (original != null) {
            Node next = new Node(original.val);
            copy.next = next;
            copy = next;
            indexToNodeCopy.put(i, copy);
            nodeToIndex.put(original, i);
            original = original.next;
            i++;
        }

        original = head;
        for (int j = 0; j < nodeToIndex.size(); j++) {
            Node random = original.random;
            if (random == null) {
                original = original.next;
                continue;
            }
            indexToRandomIndex.put(j, nodeToIndex.get(random));
            original = original.next;
        }

        for (Map.Entry<Integer, Integer> entry : indexToRandomIndex.entrySet()) {
            indexToNodeCopy.get(entry.getKey()).random = indexToNodeCopy.get(entry.getValue());
        }

        return indexToNodeCopy.get(0);
    }
}
