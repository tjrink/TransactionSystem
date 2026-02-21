import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.UUID;

public class Account {
    enum AccountType {
        CHECKING,
        SAVINGS
    }
    
    String account_id; //A unique account id
    User account_owner; //The user who owns the account
    ArrayList<Transaction> transaction_log;

    BigDecimal account_balance = new BigDecimal(1000);

    Boolean account_active = true;


    public Account(User u, BigDecimal balance) {
        this.account_owner = u;
        this.account_id = create_account_id(); //Establishes an account id
        //TODO: Implement a hashing algorithm to determine the account id, rather than the random text

        this.account_balance = balance;
        this.transaction_log = new ArrayList<Transaction>();

        System.out.println("Account created for: " + u.user_first + " " + u.user_last + " with a balance of " + this.account_balance);
    }

    //Deposit money into an account
    public void deposit(BigDecimal amount) {
        transaction_log.add(new Transaction("DEPOSIT", amount));
        this.account_balance = this.account_balance.add(amount);
    }

    //Withdraw money from an account
    public void withdraw(BigDecimal amount) {
        transaction_log.add(new Transaction("WITHDRAWL", amount));
        this.account_balance = this.account_balance.subtract(amount);
    }

    //Close user account
    public void close_account() {
        this.account_active = false;
    }

    //Creates a random UUID to serve as an account ID
    public static String create_account_id() {
        return UUID.randomUUID().toString().replaceAll("-", "");
    }

}
