package bean;

import java.util.ArrayList;
import java.util.List;

import Constant.Constant;
import blackjack.ConsoleManager;
import common.CommonFunc;

public abstract class Human {
	// 手札
	protected List<Card> hand = new ArrayList<>();
	
	// 手札を返す
	public List<Card> getHand(){
		return hand;
	}
	
	// 手札をセットする
	public void setHand(List<Card> hand) {
		this.hand = hand;
	}
	
	// 手札を開示する
	public abstract void open();
	
	// 手札のカードをすべて見せる
	public void allOpen(String humanName) {
		StringBuilder sb = new StringBuilder();
		hand.forEach(card -> {
			sb.append(card.toString());
			sb.append(Constant.SPACE);
			
		});
		
		// 手札が複数ある時のために半角スペースを追加 -> split用の対策
		if(humanName.equals(Constant.DEALER) || humanName.equals(Constant.PLAYER)) humanName = humanName + " ";
		ConsoleManager.gameInfoPrint(humanName + "(" + CommonFunc.getScore(true, hand) + "):" + sb.toString().trim(), true);
	}
	
	// メッセージを出力する
	public void say(String humanName, String message) {
		ConsoleManager.gameInfoPrint(humanName + "「" + message + "」", true);
	}
	
	// 手札の初期化
	public void handClear() {
		hand = new ArrayList<>();
	}
	
	// 最初の行動
	public void firstAction(Deck deck) {
		CommonFunc.firstAction(deck, this);
	};
}
