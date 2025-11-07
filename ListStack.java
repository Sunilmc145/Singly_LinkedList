package SinglyLinkedList;

import java.util.LinkedList;

public class ListStack {
    LinkedList<Integer> stk = new LinkedList<Integer>();

    public void push(int data) {
        stk.addFirst(data);
    }

    public int peek() {
        if (stk.isEmpty()) {
            System.out.println("Stack is underflow....");
            return 0;
        }
        return stk.getFirst();
    }

    public int pop() {
        if (stk.isEmpty()) {
            System.out.println("Stack is underflow....");
            return 0;
        }
        return stk.removeFirst();
    }

    public void display() {
        System.out.println(stk);
    }

    public int size() {
        return stk.size();
    }
}

class MainListStack {
    public static void main(String[] args) {
    	ListStack sl = new ListStack();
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
        
        System.out.println("-----------------------------");
        
    

    }
}