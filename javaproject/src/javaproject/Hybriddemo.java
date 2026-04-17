package javaproject;


	
interface  father{
   void showfather();
		
	}
	
interface  Mother{
	void showMother();
		
	}
class Child implements  father, Mother{
	
public void showfather() {
	System.out.println( "This is the father" );
}	
	
		
public void showMother() {
	System.out.println( "This is the mother" );
}
			
			
void display() {
	System.out.println( "This is the child" );
}
}	
	
public class Hybriddemo {

public static void main(String[] args) {
	Child c= new Child();
	c.showfather();
	c.showMother();
	c.display();
		

	}

}
