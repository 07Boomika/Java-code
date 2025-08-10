package Singlylist;

public class SinglyLL {
                Nodecreation head=null;
            
            void inBegin(int data) {
                Nodecreation newNode=new Nodecreation(data);
                newNode.next=head;
                head=newNode;
            }
            void atPosition(int data) {
                Nodecreation newNode = new Nodecreation(data);
                int position = 3;

                if (head == null) {
                    head = newNode;
                    return;
                }

                Nodecreation temp = head;
                int count = 1;
                while (temp != null && count < position - 1) {
                    temp = temp.next;
                    count++;
                }

                if (temp == null) {
                    System.out.println("Position out of bounds");
                    return;
                }
                newNode.next = temp.next;
                temp.next = newNode;
            }
            void sort(){
                Nodecreation current=head;
                while(current.next!=null) {
                    if(current.data>=current.next.data) {
                    int temp=current.data;
                        current.data=current.next.data;
                        current.next.data=temp;
                    }
                    else {
                        current=current.next;
                    }
                }
                
            }
            void size(){
                Nodecreation current=head;
                int count=1;
                while(current.next!=null) {
                    count++;
                    current=current.next;
                }
                System.out.println(count);
            }
            void display() {
                if(head==null) {
                    System.out.println("Empty linked list");
                    return;
                }
                Nodecreation current=head;
                while(current.next!=null) {
                    System.out.print(current.data+" --> ");
                    current=current.next;
                }
                System.out.println(current.data);
    }

}
