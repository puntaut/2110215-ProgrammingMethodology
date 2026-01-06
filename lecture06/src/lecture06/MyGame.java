package lecture06;

public class MyGame {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Runnable r = new Runnable() {
//			// Anonymouse Inner Class
//			@Override
//			public void run() {
//				for (int i=0; i<5; i++) {
//					System.out.println("I love PM!");
//				}
//			}
//		};
		Runnable r = () -> { // ((params) -> FunctionBody)
			for (int i=0; i<5; i++) {
				System.out.println("I love PM!");
			}
		};
		// Running r Thread
		new Thread(r).start();
		
		new Thread(() -> {
			for (int i=0; i<5; i++) {
				System.out.println("I love PM!");
			}
		}).start();
	}

}
