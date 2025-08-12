package bean;

/*
 カード用のbean
*/
public class Card {
	public Card(Suite suite, Number number) {
		this.suite = suite;
		this.number = number;
	}
	
	// トランプの数字
	private Number number;
	
	// トランプのスート
	private Suite suite;
	
	public Suite getSuite() {
		return suite;
	}
	
	public Number getNumber() {
		return number;
	}
	
	public void setNumber(Number number) {
		this.number = number;
	}
	
	public enum Suite{
		SPADE("S "), CLUB("C "), DIAMOND("D "), HEART("H ");
		
		/* トランプの柄 */
		private String label;
		
		Suite(String label){
			this.label = label;
		}
		
		public String getLabel() {
			return label;
		}
	}
	
	/* トランプの数字の列挙クラス */
	public enum Number{
		n1_1(11,"A ",true), n1_2(1,"A ",false), n2(2,"2 ",true), n3(3,"3 ",true),
		n4(4,"4 ",true),n5(5,"5 ",true),n6(6,"6 ",true),n7(7,"7 ",true),
		n8(8,"8 ",true),n9(9,"9 ",true),n10(10,"10 ",true),n11(10,"J ",true),
		n12(10,"Q ",true),n13(10,"K ", true);
		
		// トランプの数字(計算値)
		private int num;
		
		// トランプの数字(カードの値）
		private String displayNum;
		
		// デッキを作る際に含めるか
		private boolean startCreate;
		
		Number(int num, String displayNum, boolean startCreate){
			this.num = num;
			this.displayNum = displayNum;
			this.startCreate = startCreate;
		}
		
		public int getNum() {
			return num;
		}
		
		public String getDisplayNum() {
			return displayNum;
		}
		
		public boolean getStartCreate() {
			return startCreate;
		}
	}
	
	@Override
	public String toString() {
		return "(" + suite.getLabel() + number.getDisplayNum() + ")";
	}
}
