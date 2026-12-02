package doubleLinkedList;

class Node {
    int data;
    Node next;
    Node prev;

    Node(int data) {
        this.data = data;
        next = null;
        prev = null;
    }
}

public class DoublyLinkedList {
    public static Node convertToDoublyLL(int[] arr) {
        Node head = new Node(arr[0]);
        Node temp = head;

        for(int i=1; i<arr.length; i++) {
            Node newNode = new Node(arr[i]);

            newNode.prev = temp;

            temp.next = newNode;

            temp = newNode;
        }

        return head;
    }

    public static void printLL(Node head) {
        Node temp = head;

        while(temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
    }

    public static void printReverseLL(Node head) {
        Node temp = head;

        while(temp.next != null) {
            temp = temp.next;
        }

        while(temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }

        System.out.println();
    }

    public static Node insertAtHead(Node head, int val) {
        Node newNode = new Node(val);

        head.prev = newNode;
        newNode.next = head;

        head = newNode;

        return head;
    }

    public static void insertBeforeTail(Node head1, int val) {
        Node temp = head1;

        while(temp.next.next != null) {
            temp = temp.next;
        }

        Node tailNode = temp.next;

        temp.next = null;
        tailNode.prev = null;

        Node newNode = new Node(val);

        temp.next = newNode;
        newNode.prev = temp;

        newNode.next = tailNode;
        tailNode.prev = newNode;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40};

        Node head = convertToDoublyLL(arr);

        System.out.println(head.data);

        printLL(head);

        printReverseLL(head);

        Node head1 = insertAtHead(head, 5);

        System.out.println(head1.data);

        printLL(head1);

        printReverseLL(head1);

        insertBeforeTail(head1, 50);

        printLL(head1);
    }
}
