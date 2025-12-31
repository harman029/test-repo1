//polymorphism
abstract class Atm {
	abstract void Withdraw(int amount);
	abstract void Deposit(int amount);
	abstract void Balance();
}

class sbi extends Atm {

	@Override
	void Withdraw(int amount) {
		System.out.println(amount);
	}

	@Override
	void Deposit(int amount) {
		System.out.println(amount);
	}

	@Override
	void Balance() {
		System.out.println("Balance");
	}
}

public class override {
	public static void main(String[] args) {
		Atm a = new sbi();
		a.Balance();
		a.Deposit(10000);
		a.Withdraw(20000);
	}

}
