package Data_Structure;
import java.util.ArrayList;


public class Dynamicstack {
	public static void main(String args[]) {
		ArrayList<Integer> s=new ArrayList<Integer>();
		
		//push elements
		s.add(10);
		s.add(20);
		s.add(30);
		
		//before pop
		System.out.println(s);
		
		//pop and print the top element
		System.out.println(s.get(s.size() - 1) + "  popped from Stack");
		s.remove(s.size() - 1);
		
		//After pop
		System.out.println(s);
		
		//peek all elements in the stack
		System.out.println("Elements present in stack:");
		while(!s.isEmpty()) {
			System.out.println(s.get(s.size() - 1) + " ");
			s.remove(s.size() - 1);

		}
		
		//Aftre all elements pop
		System.out.println(s);
		System.out.println(" Stack Size: "+ s.size());




 
		
		

	}

}
