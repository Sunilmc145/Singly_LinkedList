package SinglyLinkedList;

class Node {
	int data;
	Node next;

	public Node(int data) {
		this.data = data;
	}
}

class Main {
	public static void main(String[] args) {
		Node n1 = new Node(28);
		Node n2 = new Node(35);
		Node n3 = new Node(48);
		Node n4 = new Node(56);

		Node head = n1;
		n1.next = n2;
		n2.next = n3;
		n3.next = n4;
		n4.next = new Node(67);

		Node temp = head;
		while (temp != null) {
			System.out.println(temp.data);
			temp = temp.next;
		}
	}
}