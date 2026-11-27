package testing;

public interface Animal {
	void walk();

	void bark();

	void eat();

	default void print() {
		System.out.print("This is animal interface");
	}
}
