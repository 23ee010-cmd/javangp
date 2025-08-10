package singlylinked;

public class SllDriver {
	public static void main(String[] args) {
		Singlyll sll=new Singlyll();
		sll.inbegin(17);
		sll.inbegin(28);
		sll.inbegin(14);
		sll.inbegin(66);
		sll.inbegin(22);
		sll.inbegin(05);
		sll.inbegin(96);
		sll.inbegin(06);
		sll.del(66);
		sll.bubblesort();
		sll.display();
		
	}

}
