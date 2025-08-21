package demoInterface;

public interface InterfaceContain {
	int num;
	// Static block
	static{
		System.out.println("Inside the static block");
	}
	// Non-static block
	{
		System.out.println("Inside the non-static block");
	}
	// Constructor of interface
	InterfaceContain(int num){
		this.num=num;;
	}
	// Main method
	public static void main(String args) {
		System.out.println("Inside the main method");
	}
}
