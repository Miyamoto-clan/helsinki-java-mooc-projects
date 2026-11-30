
public class YourFirstBankTransfer {

    public static void main(String[] args) {
        // Do not touch the code in Account.java
        // write your program here
        Account mathewAccount = new Account("Matthews account", 1000.00);
        System.out.println("Matthew's account: " + mathewAccount);
        Account myAccount = new Account("My account", 0.00);
        System.out.println("My account: " + myAccount);

        mathewAccount.withdrawal(100.00);
        myAccount.deposit(100.00);

        System.out.println("Matthew's new balance: " + mathewAccount);
        System.out.println("My new balance " + myAccount);
    }
}
