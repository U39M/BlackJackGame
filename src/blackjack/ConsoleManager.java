package blackjack;

import java.util.Scanner;

import Constant.Constant;
import Constant.SettingConst;
import bean.Dealer;
import bean.Player;

public class ConsoleManager {
	private static final Scanner sc = new Scanner(System.in);
	
	private ConsoleManager() {throw new AssertionError();}
	
	public static final void gameInfoPrint(String printStr, Boolean writeLine) {
		if(SettingConst.SHOULD_OPERATE) {
			if(writeLine) {
				System.out.println(printStr);
			}else {
				System.out.print(printStr);
			}
		}
	}
	
	public static final void handOpen(Dealer dealer, Player player, boolean dealerAllOpen) {
		if(SettingConst.SHOULD_OPERATE) {
			if(dealerAllOpen) {
				dealer.allOpen(Constant.DEALER);
			}else {
				dealer.open();
			}
			player.open();
			printSeparator();
		}
	}
	
	public static final void printSeparator() {
		gameInfoPrint(Constant.SEPARATOR_STR, true);
	}
	
	public static final void printSeparatorEnd() {
		gameInfoPrint(Constant.EMPTY, true);
		gameInfoPrint(Constant.SEPARATOR_STR_END, true);
		gameInfoPrint(Constant.EMPTY, true);
	}
	
	public static final String choiceBetMoney() {
		gameInfoPrint(Constant.CHOICE_USER_BET, false);
		String inputStr = sc.nextLine()
;		return inputStr;
	}
	
	public static final String choicePlayerAction(Player player, boolean nowSplitTurn) {
		String playerName = Constant.PLAYER;
		
		if(player.isSplit()) {
			playerName = nowSplitTurn ? Constant.PLAYER_2 : Constant.PLAYER_1;
		}
		
		StringBuilder sb = new StringBuilder();
		sb.append(Constant.CHOICE_USER_ACTION1);
		if(player.possibleDoubleDown()) sb.append(Constant.CHOICE_USER_ACTION2);
		if(player.possibleSplit()) sb.append(Constant.CHOICE_USER_ACTION3);
		sb.append(Constant.CHOICE_USER_ACTION_END);
		
		gameInfoPrint(playerName + sb.toString(), false);
		String inputStr = sc.nextLine();
		return inputStr;
	}
	
	public static final String choiceUserAction() {
		gameInfoPrint(Constant.CHOICE_USER_ACTION, false);
		String inputStr = sc.nextLine();
		return inputStr;
	}
	
	public static final void gameStartUp() {
		ConsoleManager.gameInfoPrint(Constant.SEPARATOR_STR_END, true);
		ConsoleManager.gameInfoPrint(Constant.SEPARATOR_STR_END, true);
		ConsoleManager.gameInfoPrint(Constant.HELLO, true);
		ConsoleManager.gameInfoPrint(Constant.SEPARATOR_STR_END, true);
	}
	
	public static final void gameStart(int pocketMoney) {
		ConsoleManager.gameInfoPrint(Constant.SEPARATOR_STR, true);
		ConsoleManager.gameInfoPrint(Constant.GAME_START, true);
		ConsoleManager.gameInfoPrint(Constant.SEPARATOR_STR, true);
		ConsoleManager.gameInfoPrint(" " + Constant.PLAYER + Constant.TEACH_POKET_MONEY + pocketMoney, true);
	}
	
	public static final void resultMoney(int pocketMoney) {
		ConsoleManager.gameInfoPrint(" " + Constant.PLAYER + Constant.TEACH_POKET_MONEY + pocketMoney, true);
		if(pocketMoney >= SettingConst.POCKET_MONEY) {
			ConsoleManager.gameInfoPrint(" "+(pocketMoney - SettingConst.POCKET_MONEY)+Constant.RESULT_EARNED, true);			
		}else {
			ConsoleManager.gameInfoPrint(" "+(SettingConst.POCKET_MONEY - pocketMoney)+Constant.RESULT_LOST, true);
		}
	}
	
	public static final void gameFinish() {
		ConsoleManager.gameInfoPrint(Constant.THANKS, true);
	}
}
