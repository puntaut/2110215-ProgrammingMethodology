import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class MyGame {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Monster> monsters = new ArrayList<Monster>();
		monsters.add(new Monster("Pokemon", 100, 50));
		monsters.add(new Monster("jojo", 70, 10));
		monsters.add(new Monster("Chopper", 1000, 700));
		Collections.sort(monsters); //YedKeee
		System.out.println("Patter1: ");
		for (Monster m : monsters) {
			System.out.println(m);
		}
		
		System.out.println("Patter2: ");
		Iterator<Monster> i = monsters.iterator();
		while (i.hasNext()) {
			System.out.println(i.next());
		}
		
//		System.out.println("Comparable: ");
//		monsters.get(0).compareTo(monsters.get(1));
//		ArrayList<Monster> sorted_monsters = Collections.sort(monsters);
	}


}
