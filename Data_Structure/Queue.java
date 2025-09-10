package Data_Structure;

public class Queue {
	int size=5;
	int item[] = new int[size];
	int front,rear;
	
	Queue(){
		front=rear=-1;
	}
	boolean isFull() {
		if(rear==size-1) {
			return true;
		}
		    return false;
		}
	boolean isEmpty() {
		if(front==-1)
			return true;
		else
			return false;
	}
	 void enQueue(int element) {
		 if(isFull()) {
			 System.out.println("queue is full");
		 }else {
			 if (front==-1)
				 front=0;
			 rear++;
			 item[rear]=element;;
			 System.out.println("Insterted"+ element);
		 }
	 }
	 int deQueue(int element) {
	 if(isEmpty()) {
		 System.out.println("Queue is empty");
		 return (-1);
	 }else {
		 element = item[front];
		 if(front >=rear) {
			 front=-1;
			 rear = -1;
		  }else {
			  front++;
			  
		  }
		 System.out.println("Deleted ->" +element);
		 return(element);
	    }
	 }
	  void display() {
		  int i;
		  if( isEmpty()) {
			  System.out.println("Empty queue");
		  }else {
			  System.out.println("\nFront index->" +front);
			  System.out.println("Items ->");
			  for(i=front;i<=rear;i++)
				System.out.print(item[i] + " ");
			  
			  System.out.println("\nRear index->" +rear);
		  }
	  }
public static void main(String args[]) {
	Queue q=new Queue();
	q.enQueue(1);
	q.enQueue(2);
	q.enQueue(3);
	q.enQueue(4);
	q.enQueue(5);
	
	//q.deQueue(4);
	q.display();
	
	
	//when had more than 5 elemnts it display full
	//q.enQueue(6);

	System.out.println(q);

}

}
