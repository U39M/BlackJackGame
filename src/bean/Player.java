package bean;

import java.util.ArrayList;
import java.util.List;

import Constant.Constant;
import blackjack.ConsoleManager;
import common.CommonFunc;

public class Player extends Human{
	private Integer pocketMoney = 0;
	private Integer betMoney = 0;
	private boolean isStand = false;
	private boolean isBurst = false;
	private boolean isSplit = false;
	private boolean isSplitStand = false;
	private boolean isSplitBurst = false;
	
	private List<Card> secondHand = new ArrayList<>();
	
	public Player(int pocketMoney) {
		this.pocketMoney = pocketMoney;
	}
	
	@Override
	public void firstAction(Deck deck) {
		betMoney = 0;
		setStand(false);
		setBurst(false);
		setSplit(false);
		setSplitStand(false);
		setSplitBurst(false);
		
		super.firstAction(deck);
	}
	
	@Override
	public void handClear() {
		this.secondHand = new ArrayList<>();
		super.handClear();
	}
	
	@Override
	public void open() {
		allOpen(Constant.PLAYER);
	}
	
	@Override
	public void allOpen(String humanName) {
		if(!secondHand.isEmpty()) {
			super.allOpen(Constant.PLAYER_1);
			StringBuilder sb2 = new StringBuilder();
			secondHand.forEach(card -> {
				sb2.append(card.toString());
				sb2.append(Constant.SPACE);
			});
			
			ConsoleManager.gameInfoPrint(Constant.PLAYER_2 + " (" + CommonFunc.getScore(true, secondHand) + "): " + sb2.toString().trim(), true);
		}else {
			super.allOpen(humanName);
		}
	}
	
	public boolean possibleSplit() {
		boolean possibleSplit = false;
		if(super.hand.size() == 2 && !isSplit && betMoney * 2 <= pocketMoney) {
			Card.Number firstCardNum = super.hand.get(0).getNumber();
			Card.Number secondCardNum = super.hand.get(1).getNumber();
			if(firstCardNum.getNum() == secondCardNum.getNum()
					|| firstCardNum.getDisplayNum().equals(secondCardNum.getDisplayNum())) {
				possibleSplit = true;
			}
		}
		return possibleSplit;
	}
	
	public boolean possibleDoubleDown() {
		boolean possibleDoubleDown = false;
		if(super.hand.size() == 2 && !isSplit && betMoney * 2 <= pocketMoney) {
			possibleDoubleDown = true;
		}
		return possibleDoubleDown;
	}
	
	@SuppressWarnings("unchecked")
	public void split(Deck deck) {
		if(super.hand.size() == 2) {
			List<Card> localHand = (List<Card>)((ArrayList<Card>)super.hand).clone();
			super.hand = new ArrayList<>();
			super.hand.add(localHand.get(0));
			super.hand.add(localHand.get(1));
			
			CommonFunc.draw(deck, secondHand);
			CommonFunc.draw(deck, super.hand);
		};
	}
	
	public Integer getPocketMoney() {
		return pocketMoney;
	}
	
	public void setPocketMoney(Integer pocketMoney) {
		this.pocketMoney = pocketMoney;
	}
	
	public Integer getBetMoney() {
		return betMoney;
	}
	
	public void setBetMoney(Integer betMoney) {
		this.betMoney = betMoney;
	}
	
	public boolean isStand() {
		return isStand;
	}
	
	public void setStand(boolean isStand) {
		this.isStand = isStand;
	}
	
	public boolean isBurst() {
		return isBurst;
	}
	
	public void setBurst(boolean isBurst) {
		this.isBurst = isBurst;
	}
	
	public List<Card> getSecondHand(){
		return secondHand;
	}
	
	public void setSecondHand(List<Card> secondHand) {
		this.secondHand = secondHand;
	}
	
	public boolean isSplit() {
		return isSplit;
	}
	
	public void setSplit(boolean isSplit) {
		this.isSplit = isSplit;
	}
	
	public boolean isSplitStand() {
		return isSplitStand;
	}
	
	public void setSplitStand(boolean isSplitStand) {
		this.isSplitStand = isSplitStand;
	}
	
	public boolean isSplitBurst() {
		return isSplitBurst;
	}
	
	public void setSplitBurst(boolean isSplitBurst) {
		this.isSplitBurst = isSplitBurst;
	}
}
