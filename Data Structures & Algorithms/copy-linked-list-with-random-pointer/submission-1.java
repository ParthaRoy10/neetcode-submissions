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
        Map<Node,Node> mapp = new HashMap<>();

        Node root = head;
        while(root != null){
            Node temp = new Node(root.val);
            mapp.put(root,temp);
            root = root.next;
        }

        root=head;
        Node res = mapp.get(root);
        Node resn = res;

        while(root != null){
            resn.next = mapp.get(root.next);
            resn.random = mapp.get(root.random);
            resn = resn.next;
            root=root.next;
        }

        return res;
    }
}
