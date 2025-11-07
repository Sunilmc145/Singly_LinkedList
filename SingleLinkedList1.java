package SinglyLinkedList;

class Node1 {
    int data;
    Node next;

    Node1(int data) {
        this.data = data;
        this.next = null;
    }
}

public class SingleLinkedList1 {
    Node head;

    public void add(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    public void PrintElementsFWD() {
        printEleF(head);
        System.out.println();
    }

    void printEleF(Node start) {
        if (start == null)
            return;
        System.out.print(start.data + " ");
        printEleF(start.next);
    }

    public void PrintElementsBWD() {
        printEleB(head);
        System.out.println();
    }

    void printEleB(Node start) {
        if (start == null)
            return;
        printEleB(start.next);
        System.out.print(start.data + " ");
    }
}

class SingleMain1 {
    public static void main(String[] args) {
        SingleLinkedList1 sl = new SingleLinkedList1();
        sl.add(25);
        sl.add(36);
        sl.add(43);
        sl.add(57);

        sl.PrintElementsFWD();

        sl.PrintElementsBWD();
    }
}
