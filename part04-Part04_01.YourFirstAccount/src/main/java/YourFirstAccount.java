
public class YourFirstAccount {

    public static void main(String[] args) {
        // Do not touch the code in Account.java
        // Write your program here

        Account janeAccount = new Account("Jane's account: ", 100.000);
        System.out.println("Initial balance: " + janeAccount);

        janeAccount.deposit(20.00);
        System.out.println("Balance: " + janeAccount);
    }
}
