import java.util.UUID;

public class Account {
    
    String account_id; //A unique account id
    User account_owner; //The user who owns the account

    public Account() {
        this.account_id = create_account_id();
    }

    public static String create_account_id() {
        return UUID.randomUUID().toString().replaceAll("-", "");
    }

}
