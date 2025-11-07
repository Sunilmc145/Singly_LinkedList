package SinglyLinkedList;

import java.util.Scanner;

public class LinkedList {  //Single inked List Dynamic

    static class Node
    {
        int data;
        Node next;
        Node(int data)
        {
            this.data=data;
        }
    }

    public static void main(String[] args) {
        Node head=null;
        Node tail=null;
        Scanner sc= new Scanner(System.in);
        System.out.println("Press Zero To Stop ");
        while(true)
        {
            int ele=sc.nextInt();//25
            if(ele==0)
                break;
            if(head==null)
                tail=head=new Node(ele);
            else
            {
                /*
                Node temp=head;
                while(temp.next!=null)
                {
                    temp=temp.next;
                }
                temp.next=new Node(ele);
                */
                tail.next=new Node(ele);
                tail=tail.next;
            }
        }
        System.out.println("user entred Values: ");
        Node temp=head;
        while(temp!=null)
        {
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
}