package Data_Structure;
import java.util.LinkedList;
import java.util.Queue;

public class QueueDynamic {

	public static void main(String[] args) {
		Queue<String> queue = new LinkedList<>();
		
		//add elements to the queue
		queue.add("apple");
		queue.add("mango");
		queue.add("cherry");
		queue.add("pineapple");
		System.out.println("Queue"+ queue);
		
		//remove the elementsat the front of the queue
		String front=queue.remove();
		System.out.println("remove element:" +front);

		//print the update queue
		System.out.println("Queue after remove"+ queue);
		
		//add another elements to the queue
		queue.add("Date");
		
		//peek at the elements at the front of queue
		String peeked=queue.peek();
		System.out.println("Peeked element:" +peeked);
		
		//print the update queue
		System.out.println("queue after peek element:" +queue);

		

				
		

	}

}
