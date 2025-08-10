package singlylinked;

import stringbasics.string;

 class DNode {
	int data;
	Object next;
	DNode prev;
}
class process extends DNode{
	DNode head;
	DNode tail;
	void insertBegin(int data) {
		DNode newNode=new DNode();
		newNode.data=data;
		newNode.next=null;
		newNode.prev=null;
		if(head==null) {
			head=newNode;
			tail=newNode;
		}
		else {
			head.prev=newNode;
			newNode.next=data;
			head=newNode;
			
		}
	}
	void display() {
		DNode temp=new DNode();
		temp=head;
		while(temp!=null) {
			System.out.println(temp.data);
			temp=(DNode) temp.next;
		}
	}
}
public class DoubleNode extends process {
	public static void main(String[] args) {
		//TODO- Auto-generated method sub
		DoubleNode  d=new DoubleNode();
		d.insertBegin(12);
		d.insertBegin(14);
		d.display();
		
	}		
}