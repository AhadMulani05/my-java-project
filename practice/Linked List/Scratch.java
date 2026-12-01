class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class Scratch {
    public static Node convertArray(int[] arr) {
        Node head = new Node(arr[0]);
        Node mover = head;

        for(int i=1; i<arr.length; i++) {
            Node temp = new Node(arr[i]);
            mover.next = temp;
            mover = temp;
        }

        return head;
    }

    public static int lengthOfLL(Node head) {
        int len = 0;
        Node temp = head;

        while(temp != null) {
            len++;
            temp = temp.next;
        }

        return len;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};

        Node head = convertArray(arr);

        System.out.println(head.data);

        Node temp = head;

        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }

        int len = lengthOfLL(head);
        System.out.println(len);
    }
}
