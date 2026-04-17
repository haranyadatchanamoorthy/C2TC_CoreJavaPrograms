package nonaccessmodifiers;

public class StaticDemo {
	
	//static variable 
	static int count;
	
	//static method 
	static void  display() {
		count=20;
		System.out.println("displaying the static variable count; "+count);
		
	}
	//static block 
	static {
		System.out.println("This is the static block");
	}
	

	public static void main(String[] args) {
	    System.out.println("this is the main method");
	    display();

	}

}
