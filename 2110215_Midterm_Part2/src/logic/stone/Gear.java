package logic.stone;

import logic.game.GameManager;

public class Gear extends Stone {
	private int upgradeValue;
	private int durability; //??
	
	public Gear(int posX, int posY) {
		super(posX, posY);
		this.durability = 2;
		this.upgradeValue = 1;
	}
	
	public Gear(int posX, int posY, int upgradeValue) {
		super(posX, posY);
		this.durability = 2;
		this.setUpgradeValue(upgradeValue);
	}
	
	@Override
	public void dig(int digPower) {
		if (digPower > durability) {
			this.durability = 0;
			this.destroy();
		}
		else {
			this.durability -= digPower;
		}
	}
	
	public void destroy() {
		GameManager instance = GameManager.getInstance();
		instance.addDigPower(this.upgradeValue);
		super.destroy();
	}

	public int getUpgradeValue() {
		return upgradeValue;
	}

	public void setUpgradeValue(int upgradeValue) {
		upgradeValue = (upgradeValue >= 1) ? upgradeValue : 1;
		this.upgradeValue = upgradeValue;
	}

	public int getDurability() {
		return durability;
	}

	public void setDurability(int durability) {
		this.durability = durability;
	}
	
}
