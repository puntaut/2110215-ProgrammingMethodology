package logic.stone;

import java.util.ArrayList;
import utils.GameUtilities;

public class Dynamite extends Stone {
	public Dynamite(int posX, int posY) {
		super(posX, posY);
	}
	
	@Override
	public void destroy() {
		super.destroy();
		ArrayList<Stone> stones = GameUtilities.getAdjacentStones(this.posX, this.posY);
		for (Stone stone: stones) {
			stone.destroy();
		}	
	}
}
