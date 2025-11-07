package SinglyLinkedList;

public class SingleLinkListStack {
    
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    Node top;
    int size = 0;

    public void push(int data) {
        Node n = new Node(data);
        n.next = top;
        top = n;
        size++;
    }

    public int peek() {
        if (top == null) {
            System.out.println("Stack is underflow....");
            return 0;
        }
        return top.data;
    }

    public int pop() {
        if (top == null) {
            System.out.println("Stack is underflow....");
            return 0;
        }
        int data = top.data;
        top = top.next;
        size--;
        return data;
    }

    public void display() {
        disp(top);
        System.out.println();
    }

    private void disp(Node start) {
        if (start == null)
            return;
        System.out.print(start.data + " ");
        disp(start.next);
    }

    public int size() {
        return size;
    }
}

class MainSingleLinkListStack {
    public static void main(String[] args) {
    	SingleLinkListStack sl = new SingleLinkListStack();
        sl.push(28);
        sl.push(45);
        sl.push(57);
        sl.push(98);
        sl.display();
        System.out.println("Number of elements: " + sl.size());
        System.out.println("Peek element: "+sl.peek()); // 98
        System.out.println("Peek element: "+sl.peek());  // 98
        sl.display();
        System.out.println("Number of elements: " + sl.size());
        System.out.println("Popped element: "+sl.pop());  // 45
        System.out.println("Popped element: "+sl.pop());  // 28
        sl.display();
        System.out.println("Number of elements: " + sl.size());
    }
}