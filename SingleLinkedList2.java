package SinglyLinkedList;

import java.util.Stack;

public class SingleLinkedList2 {
	Node head;

	class Node {
		int data;
		Node next;

		Node(int data) {
			this.data = data;
			this.next = null;
		}
	}

	void add(int data) {
		if (head == null) {
			head = new Node(data);
		} else {
			Node temp = head;
			while (temp.next != null) {
				temp = temp.next;
			}
			temp.next = new Node(data);
		}
	}

	public void display() {
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.data);
			if (temp.next != null)
				System.out.print("->");
			temp = temp.next;
		}
		System.out.println();
	}

	public void reverse() {
		Node prev = null;
		Node curr = head;
		Node next = null;
		while (curr != null) {
			next = curr.next;
			curr.next = prev;
			prev = curr;
			curr = next;
		}
		head = prev;
	}

	/*
	public int size() 
	{
		int count=0;
		Node temp=head;
		while(temp!=null)
		{
			temp=temp.next;
			count++;
		}
		return count;
	}
	*/
	
	int size()
	{
		return size(head);
	}
	int size(Node start)
	{
		if(start==null)
			return 0;
		return 1 + size(start.next);
	}

	public int sum() {
		return sum(head);
	}
	private int sum(Node start) {
		if(start==null)
			return 0;
		return start.data+sum(start.next);
	}


	/*
	public int getmiddleNode() {
		return getMiddle(head,size()/2);
	}
	 int getMiddle(Node start, int index) {
		 if(start==null)
				return 0;
		 
		 if(index==0)
			 return start.data;
		 
		 return getMiddle(start.next, index-1);
	}
	*/
	

	public int getmiddleNode() {
		Node slow=head;
		Node fast=head;
		while(fast!=null && fast.next!=null)
		{
			slow=slow.next;
			fast=fast.next.next;
		}
		return slow.data;
	}
	
	boolean isloop()
	{
		Node slow=head;
		Node fast=head;
		while(fast!=null && fast.next!=null)
		{
			slow=slow.next;
			fast=fast.next.next;
			if(slow==fast)
				return true;
		}
		return false;
	}

	public void rotateleft(int k) {
		k = k%size();
		if(k==0)
			return;
		Node tail=head,found=null;
		while(tail.next!=null)
		{
			if(k==1)
			{
				found=tail;
			}
			tail=tail.next;
			k--;
		}
		tail.next=head;
		head=found.next;
		found.next=null;
	}

//	public boolean isPalindrome() {
//		Node slow=head;
//		Node fast=head;
//		while(fast!=null && fast.next!=null)
//		{
//			slow=slow.next;
//			fast=fast.next.next;
//		}
//		Node first=head;
//		Node second = reverse(slow);
//		
//		while(second!=null && first!=null)
//		{
//			if(second.data!=first.data)
//				return false;
//			second = second.next;
//			first = first.next;
//		}
//		return true;
//	}
	
	public boolean isPalindrome() {
	    Node slow = head;
	    Node fast = head;
	    Stack<Integer> stack = new Stack<>();

	    while (fast != null && fast.next != null) {
	        stack.push(slow.data);
	        slow = slow.next;
	        fast = fast.next.next;
	    }
	    if (fast != null) {
	        slow = slow.next;
	    }
	    while (slow != null) {
	        if (stack.pop() != slow.data) {
	            return false;
	        }
	        slow = slow.next;
	    }
	    return true;
	}

	
	Node reverse(Node hd)
	{
		Node prev = null;
		Node curr = hd;
		Node next = null;
		while(curr!=null)
		{
			next=curr.next;
			curr.next=prev;
			prev = curr;
			curr = next;
		}
		return prev;
	}
}


class SingleMain2 {
    public static void main(String[] args) {
        SingleLinkedList2 sl = new SingleLinkedList2();
        sl.add(25);
        sl.add(36);
        sl.add(48);
        sl.add(63);
        sl.add(57);
        sl.display();
       
       sl.reverse();
       sl.display();
       
       System.out.println("----------------");

       sl.size();
       System.out.println("Num of nodes: "+sl.size());
       
       System.out.println("----------------");

       sl.sum();
       System.out.println("Sum of nodes: "+sl.sum());
       
       System.out.println("----------------");

       sl.getmiddleNode();
       System.out.println("Middele node is: "+sl.getmiddleNode());
       
       System.out.println("----------------");

       SingleLinkedList2.Node a = sl.new Node(10);
       SingleLinkedList2.Node b = sl.new Node(20);
       SingleLinkedList2.Node c = sl.new Node(30);
       SingleLinkedList2.Node d = sl.new Node(40);
       SingleLinkedList2.Node e = sl.new Node(50);
       sl.head=a;
       a.next=b;
       b.next=c;
       c.next=d;
       d.next=e;
       e.next=c;
       if(sl.isloop())
    	   System.out.println("Loop detected");
       else
    	   System.out.println("Loop not detected");
       
       System.out.println("----------------");
       
       sl.head=a;
       a.next=b;
       b.next=c;
       c.next=d;
       d.next=e;
       e.next=null;
       sl.display();
       sl.rotateleft(2);
       sl.display();
       
       System.out.println("----------------");
       
       SingleLinkedList2 sl1 = new SingleLinkedList2();
       sl1.add(1);
       sl1.add(2);
       sl1.add(3);
       sl1.add(2);
       sl1.add(1);
       sl1.display();	
       if(sl1.isPalindrome())
    	   System.out.println("It is Palindrome");
       else
    	   System.out.println("It is Not a Palindrome");
       
       System.out.println("----------------");
       
       
    }
}