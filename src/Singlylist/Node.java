package Singlylist;

public class Node {
	int data;
	Node link;
}
class SinglyLL extends Node {
	Node head=null;
	void innsertBegin(int data) {
		Node newnode = new Node();
		newnode.data=data;
		newnode.link=null;
		if(head == null) {
			head=newnode;
		}
		else {
			newnode.link=head;
			head=newnode;
		}
	}
    void insertEnd(int data) {
    	Node newnode=new Node();
    	newnode.data=data;
    	newnode.link=null;
    	Node temp=head;
    	while(temp.link !=null) {
    		
    	}
    }
}
