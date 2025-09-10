package basics.java;

import java.util.Hashtable;

public class HashTableDemo {

	public static void main(String[] args) {
		Hashtable<Integer,String>  studentmap = new Hashtable<Integer,String>();


		
		//storing keys/ values to Hashmap
		studentmap.put(100,  "Venkatesh");
		studentmap.put(104,  "sourav");
		studentmap.put(101,  "minakshi");
		studentmap.put(102,  "samarth");
			
			//iterative through keys
			for(Integer key : studentmap.keySet()) {
				System.out.println(  "Roll no: " + key);
			}
			
			for(String Name : studentmap.values()) {
				System.out.println(  "Names: " + Name);
			}
	}

}
