package LinkedList;

class Node {
    int val;
    Node next; // DEFAULT VALUE NULL
    Node(int val) {
        this.val = val;
    }
}

public class NodeOfLinkedList {
    static void main(String[] args) {
        Node a = new Node(10); // LinkedList.Node@8efb846
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);

        // NOW LINK
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;

        System.out.println(a);
        System.out.println(b);
        System.out.println(a.next);
        System.out.println(c);
        System.out.println(b.next);
        System.out.println(a.next.next);

        System.out.println(a.next.next.next.val);

    }
}


