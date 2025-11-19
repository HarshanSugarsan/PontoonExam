import java.util.ArrayList;
import java.util.List;

public class AllAnswers {
	public static void main(String[] args) {
		String[][] hands = {
				{"3H", "9D"},
				{"2S", "KC"},
				{"TH", "QD", "4S"},
				{"KS", "9D", "5C"},
				{"8H", "7S", "9C"},
				{"JD", "6H", "6C", "4S"},
				{"9S", "9H", "5D"},
				{"QC", "8D", "5H"},
				{"7S", "7C", "8D"},
		}; 
		String[] cardHand = {"8D", "2D", "2D"};
		String card = "2D";
		
		// Q1
        System.out.println("Q1 ValidateCard: " + ValidateCard(card));

        // Q2
        System.out.println("Q2 ValidateHand: " + ValidateHand(cardHand));

        // Q3
        System.out.println("Q3 Total Score: " + ScoreHand(cardHand));

        // Q4
        System.out.println("Q4 Bust: " + Bust(cardHand));

        // Q5
        System.out.println("Q5 Winner: " + Winner(hands));

        // Q6
        System.out.println("Q6 CardsRemaining: " + (CardsRemaining(hands)));
//        cardValues(cards);
//        validHand(cardHands);



	}
	//--------------------------------------------------------\\
	// Question 1
	public static int ValidateCard(String cardValidation) {
		String validRanks = "23456789TJQKA";
		String validSuits = "DHCS";
		cardValidation = cardValidation.toUpperCase();
		if (cardValidation == null) {
			return -1;
		}

		else if (cardValidation.isEmpty()) {
			return -2;
		}
		else if (cardValidation.length() != 2) {
			return -3;
		}

		char rankOfCard = cardValidation.charAt(0); // if card is 2D, rank = 2
		char suitOfCard = cardValidation.charAt(1); // if card is 2D, suit = D

		if (validRanks.indexOf(rankOfCard) == -1 || validSuits.indexOf(suitOfCard) == -1) {
			return -4;
		}
		else {
			return 1;
		}

	}
	//--------------------------------------------------------\\
	// Question 2
	public static int ValidateHand(String[] handValidation) {
		if (handValidation == null) {
			return -1;
		}
		else if (handValidation.length == 0) {
			return -2;
		}

		for (String card : handValidation) {
			if (ValidateCard(card) != 1) {
				return -3;
			}

		}
		return 1;

	}

	//--------------------------------------------------------\\
	// Question 3
	public static int ScoreHand(String[] hand) {
		int totalScoreInHand = 0;
		int[] ranks = {2,3,4,5,6,7,8,9};

		for (String card : hand) {
			char rank = card.charAt(0);
			if (rank >= '2' && rank <= '9') {
				totalScoreInHand += ranks[rank - '2'];
			}
			else if("TJQK".indexOf(rank) != -1) {
				totalScoreInHand += 10;
			}
			else if (rank == 'A') {
				totalScoreInHand += 11;
			}
		}
		//				for (String card : hand) {
		//					char rankOfCard = card.charAt(0);
		//					switch (rankOfCard) {
		//					case '2':
		//						totalScoreInHand += 2;
		//						break;
		//					case '3':
		//						totalScoreInHand += 3;
		//						break;
		//					case '4':
		//						totalScoreInHand += 4;
		//						break;
		//					case '5':
		//						totalScoreInHand += 5;
		//						break;
		//					case '6':
		//						totalScoreInHand += 6;
		//						break;
		//					case '7':
		//						totalScoreInHand += 7;
		//						break;
		//					case '8':
		//						totalScoreInHand += 8;
		//						break;
		//					case '9':
		//						totalScoreInHand += 9;
		//						break;
		//					case 'T':
		//					case 'J':
		//					case 'Q':
		//					case 'K':
		//						totalScoreInHand += 10;
		//						break;
		//					case 'A':
		//						totalScoreInHand += 11;
		//						break;
		//					}
		//
		//				}

		return totalScoreInHand;

	}
	//--------------------------------------------------------\\
	// Question 4
	public static boolean Bust(String[] hand) {
		int score = ScoreHand(hand);
		if (score > 21) {
			return true;
		}
		else{
			return false;
		}
		// return ScoreHand(hand) > 21;
	}
	//--------------------------------------------------------\\
	// Question 5
	public static int Winner(String[][] hand) {
		int bestHandIndex = -1; 
		int highestScoreInHand = -1;

		for (int i = 0; i < hand.length; i++) {
			if (Bust(hand[i])) {
				continue;
			}

			int score = ScoreHand(hand[i]);
			if (score > highestScoreInHand) {
				highestScoreInHand = score;
				bestHandIndex = i;
			}
			else if (score == highestScoreInHand && hand[i].length < hand[bestHandIndex].length) {
				bestHandIndex = i;

			}
		}

		return bestHandIndex;
	}	
	//--------------------------------------------------------\\
	// Question 6
	public static List<String> CardsRemaining(String hands[][]){
		String ranks = "23456789TJQKA";
		String suits = "DHCS";
		List<String> wholeDeck = new ArrayList<>();
		for (int i = 0; i < ranks.length(); i++) {
			for (int j = 0; j < suits.length(); j++) {
				wholeDeck.add("" + ranks.charAt(i) + suits.charAt(j));	
			}
		}
		System.out.println("Deck Size: " + wholeDeck.size());

		for (String[] cardsInHand : hands) {
			for (String card : cardsInHand) {
				wholeDeck.remove(card.toUpperCase());
			}
		}
		System.out.println("Deck Size After Removal: " + wholeDeck.size());
		return wholeDeck;

	}


}
