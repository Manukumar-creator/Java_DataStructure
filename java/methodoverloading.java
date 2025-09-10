package basics.java;
//polymerphism

public class methodoverloading {
	//calculate area of rectangle
	public double area(int length,int breath) {
		return length*breath;
	}
	// calcuate area of square
	public float area(float length) {
		return length*length;
	}
    //calculate area of circle
	public double area(int radius) {
		return 3.14*radius*radius;
	}
	

 public static void main (String args[]) {
	 int lenth=10;
	 int width=20;
	 
	 methodoverloading object=new methodoverloading();
	 
	 System.out.println( "Area of rectangle"+ object.area(lenth,width));
	 
	 float x =5.0f;
	 System.out.println( "Area :"+object.area(x));
	 
	 int y=4;
	 System.out.println( "Area :"+object.area(y));
 }

 }