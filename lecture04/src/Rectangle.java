
public class Rectangle implements Shapeable{
	int w, h;
	
	public Rectangle(int w, int h) {
		super();
		this.w = w;
		this.h = h;
	}

	@Override // ใน Shapeable เปรียบเสมือน abstract method เลยต้องอย่าลืมใส่ @Override ไว้
	public void draw() {
		// TODO Auto-generated method stub
		// this.LABLE = "Rectangle"; ไม่ผ่านเพราะว่า LABLE เป็น static, final (ทึก properties ใน interface เป็น constant (public final static))
		System.out.println("Draw rectagle");
		
	}

	@Override
	public double getArea() {
		// TODO Auto-generated method stub
		return this.h * this.w ;
	}
	
	public double getPerimeter() {
		return 2*(this.h+this.w);
	}

	@Override
	public String toString() {
		return "Rectangle [w=" + w + ", h=" + h + "]";
	}
	
	

}
