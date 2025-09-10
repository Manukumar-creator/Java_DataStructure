package basics.java;

public interface S implements R{
    
	public void add(int x,int y) {
		System.out.println("Value: "+(x+y));
		
	}
	public static void main(String[] args) {
		/* we can	 not create object of an interface but we
		 *  of interface by storing object of implementation class
		 *  store object */
		p p=new S();
	   	s.add(10,20);
	}
}
st