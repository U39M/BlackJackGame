package blackjack;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import Constant.Constant;
import bean.Card;
import bean.Dealer;
import bean.Deck;
import bean.Player;
import common.CommonFunc;

public class GameManage {
	private Dealer dealer;
	private Player player;
	private Deck deck;
	
	public GameManage(int pocketMoney) {
		ConsoleManager.gameStartUp();
		
		this.dealer = Dealer.getInstance();
		this.player = new Player(pocketMoney);
		this.deck = new Deck();
	}
	
	public void close() {
		ConsoleManager.resultMoney(player.getPocketMoney());
		ConsoleManager.gameFinish();
	}
	
	public boolean play() {
		int gameStatus = Constant.BATTLE_NOW;
		
		ConsoleManager.gameStart(player.getPocketMoney());
		
		firstAction();
		
		boolean exeEnd = choiceBetMoneyOrEnd();
		if(exeEnd) return exeEnd;
		
		ConsoleManager.handOpen(dealer, player, false);
		
		boolean nowSplitTurn = false;
		do {
			String userInputStr = ConsoleManager.choicePlayerAction(player, nowSplitTurn);
			if(playerAction(userInputStr, nowSplitTurn) &&
					(player.isStand() || player.isBurst())) {
				if(player.isSplit()) {
					nowSplitTurn = true;
					if(player.isSplitStand() || player.isSplitBurst()) break;
				}else {
					break;
				}
			}
		}while(true);
		
		if(player.isBurst() && player.isSplitBurst()) {
			gameStatus = Constant.DEALER_WIN;
		}else {
			dealer.drawOver17(deck);
		}
		
		judgementAction(gameStatus, player);
		
		return player.getPocketMoney() == 0;
	}
	
	private boolean choiceBetMoneyOrEnd() {
		do {
			String userInputStr = ConsoleManager.choiceBetMoney();
			if(Constant.END.equals(userInputStr.toUpperCase())) return true;
			
			try {
				int betMoney = Integer.parseInt(userInputStr);
				if(betMoney <= 0) {
					ConsoleManager.gameInfoPrint(Constant.ONE_MORE_INPUT_UNDER0, true);
				}else if(betMoney > player.getPocketMoney()) {
					ConsoleManager.gameInfoPrint(Constant.ONE_MORE_INPUT_LESS_MONEY, true);
				}else {
					player.setBetMoney(betMoney);
					player.setPocketMoney(player.getPocketMoney() - betMoney);
					break;
				}
				}catch(NumberFormatException e) {
					ConsoleManager.gameInfoPrint(Constant.ONE_MORE_INPUT, true);
			}
		}while(true);
		
		return false;
	}
	
	private void firstAction() {
		if(deck.shouldResetDeck()) {
			deck.reset();
		}
		
		player.firstAction(deck);
		dealer.firstAction(deck);
	}
	
	private boolean playerAction(String userInputStr, Boolean nowSplitTurn) {
		boolean isNotError = true;
		switch(userInputStr.toUpperCase()) {
			case Constant.HIT:
				List<Card> localHand = nowSplitTurn ? player.getSecondHand() : player.getHand();
				
				CommonFunc.draw(deck, localHand);
				
				if(CommonFunc.overHand21(localHand)) {
					if(nowSplitTurn) {
						player.setSplitBurst(true);
					}else {
						player.setBurst(true);
						if(player.isSplit()) {
							ConsoleManager.handOpen(dealer, player, false);
						}
					}
				}else {
					ConsoleManager.handOpen(dealer, player, false);
				}
				break;
			case Constant.STAND:
				if(nowSplitTurn) {
					player.setSplitStand(true);
				}else {
					player.setStand(true);
				}
				break;
			case Constant.DOUBLE_DOWN:
				if(player.possibleDoubleDown()) {
					player.setPocketMoney(player.getPocketMoney() - player.getBetMoney());
					player.setBetMoney(player.getBetMoney() + player.getBetMoney());
					CommonFunc.draw(deck, player.getHand());
					player.setStand(true);
				}else {
					isNotError = false;
					ConsoleManager.gameInfoPrint(Constant.ONE_MORE_INPUT, true);
				}
				break;
			case Constant.SPLIT:
				if(player.possibleSplit()) {
					player.setPocketMoney(player.getPocketMoney() - player.getBetMoney());
					player.split(deck);
					player.setSplit(true);
					
					ConsoleManager.handOpen(dealer, player, false);
				}else {
					isNotError = false;
					ConsoleManager.gameInfoPrint(Constant.ONE_MORE_INPUT, true);
				}
				break;
			default:
				isNotError = false;
				ConsoleManager.gameInfoPrint(Constant.ONE_MORE_INPUT, true);
				break;
		}
		return isNotError;
	}
	
	private void judgementAction(int gameStatus, Player player) {
		int betMoney = player.getBetMoney();
		
		boolean isSplitMode = player.isSplit();
		Map<String, Integer> resultList = new LinkedHashMap<>();
		
		int winnerNum = gameStatus == Constant.BATTLE_NOW ? CommonFunc.judgementWinner(dealer, player.getHand()) : gameStatus;
		resultList.put(isSplitMode ? Constant.PLAYER_1 : Constant.PLAYER, winnerNum);
		
		if(isSplitMode) {
			int winnerNum2 = gameStatus == Constant.BATTLE_NOW ? CommonFunc.judgementWinner(dealer, player.getSecondHand()): gameStatus;
			resultList.put(Constant.PLAYER_2, winnerNum2);
		}
		
		ConsoleManager.handOpen(dealer, player, true);
		
		resultList.forEach((key, val) -> {
			switch(val) {
				case Constant.DEALER_WIN:
					dealer.sayYouLose(key);
					break;
				case Constant.PLAYER_WIN:
					player.setPocketMoney(player.getPocketMoney() + (betMoney * 2));
					dealer.sayYouWin(key);
					break;
				case Constant.PLAYER_WIN_BJ:
					player.setPocketMoney(player.getPocketMoney() + (int)(betMoney * 2.5));
					dealer.sayYouWinBj(key);
					break;
				case Constant.NOTTING_WIN:
					player.setPocketMoney(player.getPocketMoney() + (betMoney));
					dealer.sayYouDraw(key);
					break;
			}
		});
		
		ConsoleManager.printSeparatorEnd();
	}
}
