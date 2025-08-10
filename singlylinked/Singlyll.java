package singlylinked;
public class Singlyll {

	Node head=null;
	//insert at beginning
	void inbegin(int data) {
		Node newNode=new Node(data);//25
		newNode.next=head;
		head=newNode;
	}
	//insert at end
	
	void atend(int data) {
		Node newNode=new Node(data);
		//if head is empty
		if(head==null) {
			head=newNode;
			return;
		}
		Node current=head;
		while(current.next!=null) {
			current=current.next;
		}
	current.next=newNode;
	}
	//insert at specific position
	void inpos(int data,int pos) {
		if(head==null||pos==0) {
			if(pos==0) {
					inbegin(data);
					return;
				}
				System.out.println("index out of bound");
				return;
	}
			Node current=head;
			int cp=1;
			while(current!=null) {
				if(cp==pos) {
					Node newNode=new Node(data);
					newNode.next=current.next;
					current.next=newNode;
					return;
				}
			current=current.next;
			cp++;
				}
			System.out.println("index out of bound");
			}

	//delete

	void del(int val) {
	
		if(head==null) {
			System.out.println("list is empty");
			return;	
		}
		Node current=head;
		if(head.data==val) {
	head=head.next;		
		}
		while(current.next!=null&&current.next.data!=val) {
			current=current.next;	
		}
		if(current.next!=null) {
		current.next=current.next.next;
		return ;
	}
	System.out.println(val+"is not in the list");
	}

	//sorting LL by bubble sort
	void bubblesort() {
		if(head==null) {
			return;
		}
		Node current=head;
		boolean flag=true;
		while(flag) {
			flag=false;
			while(current.next!=null) {
				if(current.data>current.next.data) {
			       int temp=current.data;
			       current.data=current.next.data;
			       current.next.data=temp;
			       flag=true;
				}
				current=current.next;
			}
			current=head;
		}
	}

//print element
	void display() {
		if(head==null) {
			System.out.println("empty linked list");
			return;
		}
		Node current=head;
		while(current.next!=null) {

			System.out.print(current.data+"-->");
			current=current.next;
		}
		System.out.println(current.data);
	}
}
	