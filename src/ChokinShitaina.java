class Bank {
	int deposit; // フィールド 

	void setDeposit(int deposit) { // 引数も deposit 
		this.deposit = deposit;
	}

	void showDeposit() {
		System.out.println("私の全財産は" + deposit + "円です");
	}
}

public class ChokinShitaina {
	public static void main(String[] args) {
		Bank myBank = new Bank();
		int deposit = 100000;
		myBank.setDeposit(deposit);
		myBank.showDeposit();
	}
}