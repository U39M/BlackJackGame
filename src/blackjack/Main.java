package blackjack;

import Constant.Constant;
import Constant.SettingConst;

public class Main {
	public static void main(String[] args) {
		GameManage gm = new GameManage(SettingConst.POCKET_MONEY);
		
		boolean finishGame = false;
		do {
			// ゲーム開始
			boolean exeFinish = gm.play();
			// ゲームを強制終了するか
			if(exeFinish) {
				finishGame = true;
			}else {
				finishGame = !needRetryPlay();
				ConsoleManager.printSeparatorEnd();
			}
		}while(!finishGame);
		
		gm.close();
	}
	
	private static boolean needRetryPlay() {
		Boolean needRetryPlay = null;
		
		do {
			String userInputStr = ConsoleManager.choiceUserAction();
			switch(userInputStr.toUpperCase()) {
				case Constant.YES_1:
				case Constant.YES_2:
					needRetryPlay = true;
					break;
				case Constant.No_1:
				case Constant.No_2:
					needRetryPlay = false;
					break;
				default:
					break;
			}
		}while(needRetryPlay == null);
		return needRetryPlay.booleanValue();
	}
}
