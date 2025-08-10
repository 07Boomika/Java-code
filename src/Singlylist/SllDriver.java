package Singlylist;

public class SllDriver {
	public static void main(String[] args) {
		SinglyLL sll=new SinglyLL();
		sll.display();
		sll.inBegin(2);
		sll.inBegin(3);
		sll.inBegin(9);
		sll.atPosition(23);
		sll.inBegin(25);
		sll.inBegin(5);
		sll.display();
	    sll.sort();
	    sll.display();  
	}
}