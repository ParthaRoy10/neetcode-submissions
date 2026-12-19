class LinkedList {

    class Node{
        int val;
        Node next;

        Node(){
            next = null;
        }
        Node(int val){
            this.val = val;
            next = null;
        }
    }
    Node head;
    public LinkedList() {
        head = null;
    }

    public int get(int index) {
        Node root = head;
        
        
        for(int i=0;i<index && root != null;i++){
            root = root.next;
        }
        
        return (root==null)?-1:root.val;
    }

    public void insertHead(int val) {
        Node temp = new Node(val);

        temp.next = head;
        head = temp;

    }

    public void insertTail(int val) {
        Node root = head;

        if(root == null){
            head = new Node(val);
            return;
        }
        Node dummy = new Node();
        dummy.next = head;
        while(root != null){
            dummy = root;
            root = root.next;
        }

        dummy.next = new Node(val);
    }

    public boolean remove(int index) {
        if(index < 0) return false;

        Node root = head;
        Node dummy = new Node();

        dummy.next = head;

        for(int i = 0; i < index && root != null; i++) {
            dummy = root;
            root = root.next;
        }

        if(root == null) return false;

        dummy.next = root.next;

        if(index == 0) {
            head = dummy.next;
        }

        return true;
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> lst = new ArrayList<>();
        Node root = head;

        while(root != null){
            lst.add(root.val);
            root = root.next;
        }

        return lst;
    }
}
