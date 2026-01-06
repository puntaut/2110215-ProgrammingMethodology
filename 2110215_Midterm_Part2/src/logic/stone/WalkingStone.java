package logic.stone;

import logic.game.GameManager;
import utils.GameUtilities;

public class WalkingStone extends Stone {
	public WalkingStone(int posX, int posY) {
		super(posX, posY);
	}
	
	@Override
	public void dig(int digPower) {
		if (digPower > 1) {
			GameManager instance = GameManager.getInstance();
			int score = instance.getGameScore();
			instance.setGameScore(score + 1);
		}
		super.destroy();
	}
	
	public void walk() {
		GameUtilities.moveWalkingRock(this);
	}
}
