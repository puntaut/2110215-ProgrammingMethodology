
public class Monster implements Comparable{
	String name;
	int hp;
	int mp;
	
	public Monster(String name, int hp, int mp) {
		super();
		this.name = name;
		this.hp = hp;
		this.mp = mp;
	}

	@Override
	public String toString() {
		return "Monster [name=" + name + ", hp=" + hp + ", mp=" + mp + "]";
	}
	
	@Override
	public int compareTo(Object o) {
		Monster m = (Monster) o;
		int myScore = this.hp + this.mp;
		int otherScore = m.hp + m.mp;
		if (myScore > otherScore) {
			return 1;
		} else if (myScore < otherScore){
			return -1;
		}
		else {
			return 0;
		}
//		if (o instanceof Monster) {
//			
//		}
	}
	
}
