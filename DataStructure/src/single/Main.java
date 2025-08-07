package single;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		
		LinkedList list = new LinkedList();
		list.insertBegin(1);
		list.insertBegin(2);
		list.insertBegin(3);
		list.insertBegin(4);
		list.insertBegin(5);
		
		list.display();
	}

}


class Node{
	int data;
	Node next;
	Node(int data){
		this.data=data;
		this.next=null;
		
	}
}

class LinkedList{
	Node head = null;
	void insertBegin( int data) {
		Node newnode = new Node(data);
		if(head == null)
		{
			head = newnode;
		}
		else
		{
			newnode.next = head;
			head = newnode;
//			while(temp.next!=null)
//			{
//				temp=temp.next;
//		}
//			temp.next=newnode;
//			temp = newnode;
//	}
	}
	}
	
	void display() {
		
	  Node temp = head;
	  while(temp!=null) {
		  System.out.print(temp.data+" ");
		  
		  temp= temp.next;
	  }
		}
}