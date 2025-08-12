package common;

import java.util.List;
import java.util.Optional;

import Constant.Constant;
import bean.Card;
import bean.Dealer;
import bean.Deck;
import bean.Human;

public class CommonFunc {
	// 勝者を判断する
	public static int judgementWinner(Dealer dealer, List<Card> playerHand) {
		int winnerNum = Constant.DEALER_WIN;
		if(overHand21(playerHand)) {
			// プレイヤーの手札がバーストしたため、ディーラーの勝ち
			winnerNum = Constant.DEALER_WIN;
		}else if(overHand21(dealer.getHand())) {
			// ディーラーがバーストしたため、プレイヤーの勝ち
			int playerScore = getScore(false, playerHand);
			winnerNum = playerScore == 21 ? Constant.PLAYER_WIN_BJ : Constant.PLAYER_WIN;
		}else {
			int dealerScore = getScore(false, dealer.getHand());
			int playerScore = getScore(false, playerHand);
			if(playerScore > dealerScore) {
				winnerNum = playerScore == 21 ? Constant.PLAYER_WIN_BJ : Constant.PLAYER_WIN;
			}else if(playerScore == dealerScore) {
				winnerNum = Constant.NOTTING_WIN;
			}else {
				winnerNum = Constant.DEALER_WIN;
			}
		}
		return winnerNum;
	}
	
	public static void draw(Deck deck, List<Card> hand) {
		hand.add(deck.draw());
	}
	
	public static void firstAction(Deck deck, Human human) {
		human.handClear();
		human.getHand().add(deck.draw());
		human.getHand().add(deck.draw());
	}
	
	public static int getScore(boolean aceChange, List<Card> hand) {
		if(aceChange && haveAce11(hand))aceChange(hand);
		return hand.stream().mapToInt(c -> c.getNumber().getNum()).sum();
	}
	
	public static void aceChange(List<Card> hand) {
		int haveAceInt = getManyAce11(hand);
		for(int i = 0; i < haveAceInt; i++) {
			if(getScore(false, hand) > 21) {
				Optional<Card> opt = hand.stream()
										.filter(c -> Card.Number.n1_1 == c.getNumber())
										.findFirst();
				if(opt.isPresent()) {
					Card c = opt.get();
					c.setNumber(Card.Number.n1_2);
				}
			}else {
				break;
			}
		}
	}
	
	public static int getManyAce11(List<Card> hand) {
		return (int)hand.stream().filter(c -> Card.Number.n1_1 == c.getNumber()).count();
	}
	
	public static boolean haveAce11(List<Card> hand) {
		return getManyAce11(hand) != 0;
	}
	
	public static boolean overHand21(List<Card> hand) {
		boolean over21 = false;
		int total = getScore(true, hand);
		if(total > 21) {
			over21 = true;
		}
		return over21;
	}
}
