
public class MyProgram {

	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		// Shapeable s = new Shapeable();
//		Shapeable s = new Rectangle(4, 5);
//		s.draw();
//		System.out.println(s.getArea());
//		System.out.println(s.LABLE);
//		// System.out.println(s.getPerimeter()); ไม่มีเนื่องจาก java มองเห็นแค่ method ที่อยู่ใน Shapeable
//		Rectangle r = (Rectangle) s;
//		System.out.println(r.getPerimeter());
//		
//		//--- Case นี้ compile ได้ แต่ตอน run มีโอกาสแตก
//		Shapeable s2 = new Circle(7);
//		Rectangle r2 = (Rectangle) s2;
//		r2.getPerimeter();
//		//---
		Shapeable[] entities = new Shapeable[5]; // สังเกตว่ามีการใส่แม่ในลูก
		entities[0] = new Rectangle(4,5);
		entities[1] = new Rectangle(1,2);
		entities[2] = new Circle(7);
		int null_count = 0;
		for (Shapeable s: entities) {
			try {
			System.out.println(s.getArea()); // Polymorphism (Same Code Different Action)
			showShape(s);
			} catch (NullPointerException e) {
				null_count += 1;
				System.out.println("Null Object: " + null_count);
			}
		}
	}
	
	// Generic Method ~ (Polymorphism)
	public static void showShape(Shapeable s) { //สังเกตตรงนี้
		if (s instanceof Rectangle) {
			Rectangle r = (Rectangle) s;
			System.out.println("Perimeter: " + r.getPerimeter());
		}
		s.draw(); // ทุกอย่างที่ implements Shapeable ไปก็สามารถใช้ draw() ได้ ใช้ method ของแม่ได้เป็น generic method
	}

}
