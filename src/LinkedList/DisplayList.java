package LinkedList;

public class DisplayList {
    class Node {
        int val;
        Node next;

        Node(int val){
            this.val = val;
        }
    }

    public static void displayRec(Node head){
        Node temp = head;

        if(temp == null) return;

        System.out.print(temp.val + " ");
        displayRec(temp.next);
    }

    public static void display(Node head){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();

//        for(Node temp = head; temp != null; temp = temp.next){
//            System.out.print(temp.val+" ");
//        }
    }

     void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(200);
        Node c = new Node(100);
        Node d = new Node(300);
        Node e = new Node(120);
        Node f = new Node(890);

        a.next = b; b.next = c; c.next = d;
        d.next = e; e.next = f;

//        display(a);
//        displayRec(a);

         System.out.println(get(a,3));
    }

    public static int get(Node head, int idx){
        for(int i = 0; i <idx; i++){
            head = head.next;
        }
        return head.val;
    }
}
