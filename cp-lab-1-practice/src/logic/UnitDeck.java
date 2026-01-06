package logic;

import java.util.ArrayList;

public class UnitDeck {
	private ArrayList<CardCounter> cardsInDeck;
	private String deckName;
	
	public UnitDeck(String name) {
		this.setCardsInDeck(new ArrayList<CardCounter>());
		this.setDeckName(name);
	}

	public ArrayList<CardCounter> getCardsInDeck() {
		return cardsInDeck;
	}

	public void setCardsInDeck(ArrayList<CardCounter> cardsInDeck) {
		this.cardsInDeck = cardsInDeck;
	}

	public String getDeckName() {
		return deckName;
	}

	public void setDeckName(String deckName) {
		this.deckName = (deckName.isBlank()) ? "Untitled Deck" : deckName;
	}
	
	public void addCard(UnitCard newCard, int count) {
		if (count > 0) {
			for (CardCounter c : this.getCardsInDeck()) {
				if (c.getCard().equals(newCard)) {
					int n = c.getCount();
					c.setCount(n + count);
					return;
				}
			}
			this.cardsInDeck.add(new CardCounter(newCard, count));
			return;
		}
	}
	
	public void removeCard(UnitCard toRemove, int count) {
		if (count > 0) {
			for (int i = 0; i < this.getCardsInDeck().size(); i++) {
				if (toRemove.equals(this.getCardsInDeck().get(i).getCard())) {
					if (this.getCardsInDeck().get(i).getCount() <= count) {
						this.getCardsInDeck().remove(i);
					}
					else {
						int n =  this.getCardsInDeck().get(i).getCount();
						this.getCardsInDeck().get(i).setCount(n - count);
					}
				}
			}
		}
	}
	
	public int cardCount() {
		int n = 0;
		for (CardCounter c : this.getCardsInDeck()) {
			n += c.getCount();
		}
		return n;
	}
	
	public boolean existsInDeck(UnitCard card) {
		for (CardCounter c : this.getCardsInDeck()) {
			if (c.getCard().equals(card)) {
				return true;
			}
		}
		return false;
	}
	
	public boolean equals(UnitDeck other) {
		return other.getDeckName().equals(this.getDeckName());
	}
}
