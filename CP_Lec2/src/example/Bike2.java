package example;

class Vehicle2 {
	Vehicle2(int speed) {
		System.out.println("Vehicle is created");
	}
	
	void display() {
		System.out.println("Vehicle");
	}
}

public class Bike2 extends Vehicle2 {
	Bike2() {
		super(100);// will invoke parent class constructor
		System.out.println("Bike is created");
	}
	
	@Override
	void display() {
		System.out.println("Bike");
	}

	public static void main(String args[]) {
		Bike2 b = new Bike2();
	}
}