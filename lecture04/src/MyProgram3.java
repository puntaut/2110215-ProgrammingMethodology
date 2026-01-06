
public class MyProgram3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 10;
		int b = 20;
		
		
		// ตัวแปรเก็บฟังก์ชั่น ไม่ใช่ ค่า --> Functional Programming
//		Execute add = new Execute() {
//			public int compute(int a, int b) {
//				return a+b;
//			}
//		};
		
		// Lambda Expression
		Execute add = (x,y) -> x+y;
		
//		Execute mul = new Execute() {
//			public int compute(int a, int b) {
//				return a * b;
//			}
//		};
		
		// Lambda Expression
		Execute mul = (x,y) -> x*y;
		
		System.out.println("Add: " + add.compute(a, b));
		System.out.println("Mul: " + mul.compute(a, b));
	}

}
