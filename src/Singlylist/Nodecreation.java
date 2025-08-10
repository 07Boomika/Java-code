package Singlylist;

public class Nodecreation {
	int data;
	Nodecreation next;
	Nodecreation(int d) {
		data=d;
		next=null;
	}
	public static void main(String[] args) {
		Nodecreation newNode=new Nodecreation(7);
		System.out.println(newNode.data);
		System.out.println(newNode.next);
		System.out.println(newNode);
	}

}
