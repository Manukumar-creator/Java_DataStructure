package Data_Structure;

//1. create a node class
 class Node {
	int data;                     //to store data
	Node next;         //reference to next node
	
	Node(int data){
		this.data = data;
		this.next = null;
	}

}
//2.create the link list class
class Singlylinkedlist {
	Node head; 


//3.add a new node at the end
public void append(int data) {
	Node newNode = new Node(data);    //create a new node
	
	if(head == null) {            // if list is empty
		head = newNode;
		return;
	}
	
	Node current = head;      //start from the head
	while (current.next !=null) {
		current = current.next;  //move to next node
		
	}
	current.next = newNode;         //link last node to new node
	
	}

//4.print the list
public void display() {
	Node current = head;
	while (current !=null) {
		System.out.println(current.data + "-> ");
		current = current.next;
	}
	System.out.println("null");    //end of list
}
}

//5.use the linked list
public class Main {
	public static void main(String args[]) {
		Singlylinkedlist list = new Singlylinkedlist();
		
		list.append(10);
		list.append(20);
		list.append(30);
        list.display();

	}
}