package Constant;

public class Constant {
	// 勝負中
	public static final int BATTLE_NOW = 0;
	// ディーラーの勝利
	public static final int DEALER_WIN = 1;
	// プレイヤーの勝利（21以外での勝利）
	public static final int PLAYER_WIN = 2;
	// プレイヤーの勝利（ブラックジャック）
	public static final int PLAYER_WIN_BJ = 3;
	// 引き分け
	public static final int NOTTING_WIN = 4;
	// split mode
	public static final int SPILIT_MODE = 5;
	// yes1
	public static final String YES_1 = "YES";
	// yes2
	public static final String YES_2 = "Y";
	// no1
	public static final String No_1 = "NO";
	// no2
	public static final String No_2 = "N";
	// end
	public static final String END = "END";
	// ディーラー
	public static final String DEALER = "DEALER";
	// プレイヤー
	public static final String PLAYER = "Player";
	// プレイヤー1
	public static final String PLAYER_1 = "PlayerR";
	// プレイヤー2
	public static final String PLAYER_2 = "PlayerL";
	// 空文字
	public static final String EMPTY = "";
	// 区切り文字(途中用)
	public static final String SEPARATOR_STR = "----------------------------------------";
	// 区切り文字(終わり用)
	public static final String SEPARATOR_STR_END = "****************************************";
	// あなたの文字列定数
	public static final String YOU_ARE = "You are";
	// プレイヤーの勝利（normal)メッセージ
	public static final String YOU_ARE_WIN = "congratulation. Your are win";
	// プレイヤーの勝利（ブラックジャック）メッセージ
	public static final String YOU_ARE_WIN_BJ = "congratulation. You are BLACK JACK!!";
	// プレイヤーの敗北メッセージ
	public static final String YOU_ARE_LOSE = "You are lose.";
	// 引き分けメッセージ
	public static final String YOU_ARE_DRAW = "You are draw.";
	// 謎のカード
	public static final String MYSTERIOUS_CARD = "(??)";
	// スペース
	public static final String SPACE = " ";
	// ユーザーにbet金を選ばせるメッセージ
	public static final String CHOICE_USER_BET = "\nベットするベルを入力してください(end -> 終了)\n >";
	// プレイヤーに次の行動を選ばせるメッセージ
	public static final String CHOICE_USER_ACTION = "もう一度遊びますか？\n y:yes n:no\n >";
	// プレイヤーに次の行動を選ばせるメッセージ1
	public static final String CHOICE_USER_ACTION1 = "の行動を選択してください。\n h:hit s:stay";
	// プレイヤーに次の行動を選ばせるメッセージ2(ダブルダウン）
	public static final String CHOICE_USER_ACTION2 = " d:double down";
	// プレイヤーに次の行動を選ばせるメッセージ3
	public static final String CHOICE_USER_ACTION3 = " p:split";
	// プレイヤーに次の行動を選ばせるメッセージ(End)
	public static final String CHOICE_USER_ACTION_END = "\n >";
	// hit
	public static final String HIT = "H";
	// stand
	public static final String STAND = "S";
	// double down
	public static final String DOUBLE_DOWN = "D";
	// Split
	public static final String SPLIT = "P";
	// ゲーム起動時の挨拶
	public static final String HELLO = "　ブラックジャックへようこそ！　";
	// 稼いだ報告
	public static final String RESULT_EARNED = "ベル勝ちました";
	// 損した報告
	public static final String RESULT_LOST = "ベル負けました";
	// ゲーム終了のメッセージ
	public static final String THANKS = "\n　copper_dog「Thank you for playing! :) 」　";
	// ゲーム開始のメッセージ
	public static final String GAME_START = " ゲーム開始!! ";
	// 所持ベルのメッセージ
	public static final String TEACH_POKET_MONEY = "の所持ベル -> ";
	// もう一度入力してください
	public static final String ONE_MORE_INPUT = "\n Error: もう一度入力してください \n";
	// ベル不足による、再入力のメッセージ
	public static final String ONE_MORE_INPUT_LESS_MONEY = "\n Error: ベルがたりません。もう一度入力してください \n";
	// 0以下が入力されたときの、再入力のメッセージ
	public static final String ONE_MORE_INPUT_UNDER0 = "\n Error : 0以下が入力されました。もう一度入力してください \n";
}