import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.UUID;

public class User {

    String user_id; //A unique id for each user
    String user_first; //First name
    String user_last; //Last name
    
    ArrayList<Account> accounts_owned; //List of all associated user accounts

    public User(String first, String last) {
        this.user_first = first;
        this.user_last = last;

        this.user_id = generate_user_id(); //Creates a random UUID to serve as the user account

        this.accounts_owned = new ArrayList<Account>(); //Initialize a list to hold accounts
    }



    public void create_account(BigDecimal balance) {
        this.accounts_owned.add(new Account(this, balance));
    }
        








    
    public static String generate_user_id() {
        return UUID.randomUUID().toString().replaceAll("-", "");
    }
}
