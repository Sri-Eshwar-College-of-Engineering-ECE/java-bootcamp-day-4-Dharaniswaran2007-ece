import java.util.Scanner;
public class Bank {
	long accountnumber;
	float balance;
	static String bank="State Bank";
	
	void display() {
		System.out.println(bank);
		System.out.println("accountnumber:"+accountnumber+ "balance:"+balance);
	}

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		Bank account1=new Bank();
		Bank account2=new Bank();
		Bank account3=new Bank();
		
		System.out.println("Enter the details of account1");
		System.out.println("Enter the account number:");
		account1.accountnumber=scanner.nextLong();
		System.out.println("Enter the account balance:");
		account1.balance=scanner.nextFloat();
		
		System.out.println("Enter the details of account2");
		System.out.println("Enter the account number:");
		account2.accountnumber=scanner.nextLong();
		System.out.println("Enter the account balance:");
		account2.balance=scanner.nextFloat();
		
		System.out.println("Enter the details of account3");
		System.out.println("Enter the account number:");
		account3.accountnumber=scanner.nextLong();
		System.out.println("Enter the account balance:");
		account3.balance=scanner.nextFloat();

		System.out.println("the details of account1");
		account1.display();
		System.out.println("the details of account2");
		account2.display();
		System.out.println("the details of account3");
		account3.display();
		
	}

}
