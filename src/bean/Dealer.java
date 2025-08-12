package bean;

import Constant.Constant;
import blackjack.ConsoleManager;
import common.CommonFunc;

public class Dealer extends Human{
	private static final Dealer instance = new Dealer();
	
	public static Dealer getInstance() {
		return instance;
	}
	
	private Dealer() {
	}
	
	@Override
	public void open() {
		StringBuilder sb = new StringBuilder();
		super.getHand().stream().findFirst().ifPresent(c -> sb.append(c.toString()));
		sb.append(Constant.SPACE);
		sb.append(Constant.MYSTERIOUS_CARD);
		
		ConsoleManager.gameInfoPrint(Constant.DEALER + " (" + getOpenOneScore()+ "): " + sb.toString(), true);
	}
	
	private int getOpenOneScore() {
		return hand.get(0).getNumber().getNum();
	}
	
	public void drawOver17(Deck deck) {
		int score = CommonFunc.getScore(true, super.hand);
		while(score < 17) {
			CommonFunc.draw(deck, super.hand);
			score = CommonFunc.getScore(true, super.hand);
		}
	}
	
	private String changeMsg(String playerName, String message) {
		if(playerName.equals(Constant.PLAYER)) {
			return message;
		}else {
			return message.replace(Constant.YOU_ARE, playerName + " is");
		}
	}
	
	public void sayYouWin(String playerName) {
		say(Constant.DEALER, changeMsg(playerName, Constant.YOU_ARE_WIN));
	}
	
	public void sayYouWinBj(String playerName) {
		say(Constant.DEALER, changeMsg(playerName, Constant.YOU_ARE_WIN_BJ));
	}
	
	public void sayYouLose(String playerName) {
		say(Constant.DEALER, changeMsg(playerName, Constant.YOU_ARE_LOSE));
	}
	
	public void sayYouDraw(String playerName) {
		say(Constant.DEALER, changeMsg(playerName, Constant.YOU_ARE_DRAW));
	}
}
