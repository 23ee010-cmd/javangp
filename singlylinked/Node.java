package singlylinked;

public class Node {
	int data;
	Node next;
	Node(int data){
		this.data=data;//25
		next=null;
	}
	public static void main(String[] args) {
		Node newNode=new Node(28);
				System.out.println(newNode.data);
		        System.out.println(newNode.next);
		        System.out.println(newNode);
	}
}
