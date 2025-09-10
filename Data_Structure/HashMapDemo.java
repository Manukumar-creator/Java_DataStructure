package Data_Structure;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class HashMapDemo {

	public static void main(String[] args) {
	//HashMap<Integer,String>  mymap = new HashMap<Integer,String>();

	//LinkedHashMap<Integer,String>  mymap = new LinkedHashMap<Integer,String>();
		
	TreeMap<Integer,String>  mymap = new TreeMap<Integer,String>();


		
	//storing keys/ values to Hashmap
		mymap.put(100,  "Venkatesh");
		mymap.put(104,  "sourav");
		mymap.put(101,  "minakshi");
		mymap.put(102,  "samarth");
		
		//iterative through keys
		for(Integer key : mymap.keySet()) {
			System.out.println(  "Roll no: " + key);
		}
		
		//iterative throught values (Name)
		for(String Name : mymap.values()) {
			System.out.println(  "Names:  " + Name);
		
		
		
	}

}
}
