package LearnInterface_Example_1;

//public class Person implements Tester,Developer extends Musician  {   // Not allow
public class Person extends Musician implements Tester,Developer {
	public void coding() {
		System.out.println("Person is coding");
	}
	public void testing() {
		System.out.println("Person is testing");
	}
}
