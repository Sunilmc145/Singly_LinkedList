package SinglyLinkedList;

class SingleLinkedList {

	class Node {
		int data;
		Node next;

		Node(int data) {
			this.data = data;
		}
	}

	Node head;

	// Adds the element at the last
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

	// Adds the node at the first (Head)
	void addFirst(int data) {
		Node n = new Node(data);
		n.next = head;
		head = n;
	}
	
	void add(int data, int index)
	{
		Node n = new Node(data);
		if(index==0)
		{
			n.next=head;
			head=n;
		}else {
			Node temp=head;
			while(temp!=null && index>1)
			{
				temp = temp.next;
				index--;
			}
			if(temp == null)
			System.out.println("Index not in range");
			else {
				n.next=temp.next;
				temp.next=n;
			}
		}
	}
	
	public int deleteFirst()
	{
		if(head==null)
		{
			System.out.println("List is Empty...");
			return 0;
		}
		int data=head.data;
		System.out.println(data); 
		head=head.next;
		return data;
	}
	
	public int deleteLast()
	{
		if(head==null)
		{
			System.out.println("List is empty...");
			return 0;
		}
		Node temp=head;
		Node prev=null;
		while(temp.next!=null)
		{
			prev=temp;
			temp=temp.next;
		}
		if(prev==null)
			head=null;
		else
			prev.next=null;
		System.out.println(temp.data); 
		return temp.data;
	}
	
	public int deleteAtIndex(int index) {
	    if (head == null) {
	        System.out.println("Index not in the range...");
	        return 0;
	    }
	    Node temp = head;
	    Node prev = null;

	    while (temp != null && index > 0) {
	        prev = temp;
	        temp = temp.next;
	        index--;
	    }

	    if (temp == null) {
	        System.out.println("Index not in the range...");
	        return 0;
	    }

	    if (prev == null) {
	        head = head.next;
	    } else {
	        prev.next = temp.next;
	    }
	    System.out.println(temp.data);
	    return temp.data;
	}
	
	// Displays the linked list
	public void display() 
	{
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.data);
			if (temp.next != null)
				System.out.print("->");
			temp = temp.next;
		}
		System.out.println();
	}

}

class SingleMain {
	public static void main(String[] args) {
		SingleLinkedList sl = new SingleLinkedList();
		sl.add(25);
		sl.add(36);
		sl.add(43);
		sl.add(57);
		sl.display();

		System.out.println("----------------------");
		
		sl.addFirst(98);
		sl.addFirst(77);
		sl.display();

		System.out.println("----------------------");
		
		sl.add(18,2);
		sl.display();
		
		System.out.println("----------------------");
		
		sl.deleteFirst();
		sl.display();
		
		System.out.println("----------------------");
		
		sl.deleteLast();
		sl.display();
		
		System.out.println("----------------------");
		
		sl.deleteAtIndex(2);
		sl.display();
		
			
	}
}
