class Node1 {
    int data;
    Node1 next;

    Node1(int data) {
        this.data = data;
        this.next = null;
    }
}

public class Practice {
    public static Node1 convertArrayToLL(int[] arr) {
        Node1 head = new Node1(arr[0]);
        Node1 mover = head;

        for(int i=1; i<arr.length; i++) {
            Node1 temp = new Node1(arr[i]);
            mover.next = temp;
            mover = temp;
        }

        return head;
    }

    public static int lengthOfLL(Node1 head) {
        int len = 0;
        Node1 temp = head;

        while(temp != null) {
            len++;
            temp = temp.next;
        }

        return len;
    }

    public static void printLL(Node1 head) {
        Node1 temp = head;

        while(temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
    }

    public static boolean findElement(Node1 head, int val) {
        Node1 temp = head;

        while(temp != null) {
            if(temp.data == val) return true;
        }

        return false;
    }

    public static Node1 insertAtHead(Node1 head, int val) {
        Node1 temp = new Node1(val);

        temp.next = head;
        head = temp;

        return head;
    }

    public static void insertAtTail(Node1 newHead, int val) {
        Node1 temp = newHead;

        while(temp.next != null) {
            temp = temp.next;
        }

        Node1 newNode = new Node1(val);

        temp.next = newNode;
    }

    public static void insertAtKPos(Node1 newHead, int pos, int val) {
        int len = 1;
        Node1 temp = newHead;

        while(len < pos-1) {
            len++;
            temp = temp.next;
        }

        Node1 newNode = new Node1(val);

        Node1 nextNode = temp.next;

        temp.next = null;

        temp.next = newNode;

        newNode.next = nextNode;
    }

    public static void insertBeforeValue(Node1 newHead, int val, int before) {
        Node1 temp = newHead;

        while(temp.next.data != before) {
            temp = temp.next;
        }

        Node1 newNode = new Node1(val);

        Node1 nextNode = temp.next;
        temp.next = newNode;
        newNode.next = nextNode;
    }

    public static Node1 deleteNodeAtHead(Node1 newHead) {
        Node1 temp = newHead;

        if(temp.next != null)
            temp = temp.next;

        newHead.next = null;

        return temp;
    }

    public static void deleteNodeAtTail(Node1 newHead1) {
        Node1 temp = newHead1;

        while(temp.next.next != null) {
            temp = temp.next;
        }

        temp.next = null;
    }

    public static void deleteAtKNode(Node1 newHead1, int val) {
        int len = 1;
        Node1 temp = newHead1;

        while(len < val-1) {
            len++;
            temp = temp.next;
        }

        temp.next = temp.next.next;
    }

    public static void deleteNodeAtValue(Node1 newHead1, int val) {
        Node1 temp = newHead1;

        while(temp.next.data != val) {
            temp = temp.next;
        }

        temp.next = temp.next.next;
    }

    public static void main(String[] args) {
        int[] arr = {5,1,4,2,3};

        Node1 head = convertArrayToLL(arr);

        System.out.println(head.data);

        System.out.println(lengthOfLL(head));

        printLL(head);

        boolean found = findElement(head, 5);

        System.out.println(found);

        Node1 newHead = insertAtHead(head, 10);

        System.out.println(newHead.data);

        printLL(newHead);

        insertAtTail(newHead, 12);

        printLL(newHead);

        insertAtKPos(newHead, 3, 9);

        printLL(newHead);

        insertBeforeValue(newHead, 30, 2);

        printLL(newHead);

        Node1 newHead1 = deleteNodeAtHead(newHead);

        printLL(newHead1);

        deleteNodeAtTail(newHead1);

        printLL(newHead1);

        deleteAtKNode(newHead1, 4);

        printLL(newHead1);

        deleteNodeAtValue(newHead1, 30);

        printLL(newHead1);
    }
}
