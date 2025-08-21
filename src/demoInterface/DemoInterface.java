package demoInterface;

public interface DemoInterface {
	//Public Abstract method
	void display1();
	// Default Concrete method
	default void display2() {
		System.out.println("Inside the Display2 method");
	}
	// Static concrete method
	static void display3() {
		System.out.println("Inside the Display3 method");
	}
	// Private concrete method
	private void display4() {
		System.out.println("Inside the Display4 method");
	}
}
