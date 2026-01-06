package logic;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
public class CardUtil {
	
	public static boolean isExistsInList(UnitCard card, ArrayList<UnitCard> list) {
		
		//TODO: Fill Code
		for (UnitCard c : list) {
			if (card.equals(c)) {
				return true;
			}
		}
		return false;

	}
	
	public static boolean isExistsInList(UnitDeck deck, ArrayList<UnitDeck> list) {
		
		//TODO: Fill Code
		for (UnitDeck d : list) {
			if (d.equals(deck)) {
				return true;
			}
		}
		return false;

	}
	
	public static boolean cardExistsInDeckList(ArrayList<UnitDeck> deckList, UnitCard cardToTest) {
		
		//TODO: Fill Code
		for (UnitDeck d : deckList) {
			for (CardCounter c : d.getCardsInDeck()) {
				if (c.getCard().equals(cardToTest)) {
					return true;
				}
			}
		}
		return false;
	}
	
	public static ArrayList<UnitCard> getCardsFromFile(String filename){
		
		File fileToRead = new File(filename);
		ArrayList<UnitCard> cardsFromFile = new ArrayList<UnitCard>();

		//TODO: Fill Code
		try {
			Scanner s = new Scanner(fileToRead);
			while (s.hasNextLine()) {
				String data = s.nextLine();
				String[] arr = data.split(",");
				String name = arr[0];
				int bloodCost = Integer.parseInt(arr[1]);
				int power = Integer.parseInt(arr[2]);
				int health = Integer.parseInt(arr[3]);
				String flavorText = arr[4];
				UnitCard uc = new UnitCard(name, bloodCost, power, health, flavorText);
				cardsFromFile.add(uc);
			}
		} catch (FileNotFoundException e) {
			System.out.println("Cannot find file!");
			return null;
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("File contains string with incorrect format!");
			return null;
		} catch (NumberFormatException e) {
			System.out.println("File contains string with incorrect format!");
			return null;
		}
		return cardsFromFile;
	}

	public static void printCardList(ArrayList<UnitCard> cardList, boolean verbose) {
		
		for(int i = 0; i < cardList.size(); i++) {
			System.out.println(i + ") " + cardList.get(i));
			if(verbose) {
				System.out.println("Blood Cost: " + cardList.get(i).getBloodCost());
				System.out.println(cardList.get(i).getFlavorText());
				if(i < cardList.size()-1) System.out.println("-----");
			}
		}
	}
	
	public static void printDeck(UnitDeck ud) {
		
		if(ud.getCardsInDeck().size() == 0) {
			System.out.println("EMPTY DECK");
		}else {
			for(CardCounter cc : ud.getCardsInDeck()) {
				System.out.println(cc);
			}
		}
		
		System.out.println("Total Cards: " + ud.cardCount());
	}
	
	public static void printDeckList(ArrayList<UnitDeck> deckList) {
		
		
		for(int i = 0; i < deckList.size(); i++) {
			System.out.println(i + ") " + deckList.get(i).getDeckName());
			printDeck(deckList.get(i));
			if(i < deckList.size()-1) System.out.println("-----");
		}
	}
}
