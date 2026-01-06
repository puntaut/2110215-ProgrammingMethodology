package student;

public class School {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student[] students = new Student[4];
		students[0] = new Student("Tonsak");
		students[1] = new CPStudent();
		students[2] = new UndergraduateStudent("yukyik");
		students[3] = new CPStudent();
		
		for (Student s : students) {
			s.printName(); // polymorphism = same code but different actions
		}
	}

	// generic method
	public static void hello(Student s) {
		System.out.println(s.name);
		if (s instanceof CPStudent) {
			System.out.println("I love DeepSeek");
		}
	}
}
