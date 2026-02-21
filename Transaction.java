import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Transaction {
    enum TransactionType {
        DEPOSIT,
        WITHDRAWL
    }

    String transaction_id;
    TransactionType transaction_type;

    BigDecimal transaction_amount;
    LocalDateTime transaction_timestamp;

    public Transaction(String type, BigDecimal amount) {
        this.transaction_id = create_transaction_id();

        this.transaction_amount = amount;
        this.transaction_timestamp = LocalDateTime.now();

        if (type == "DEPOSIT") {
            this.transaction_type = TransactionType.DEPOSIT;
        } else if (type == "WITHDRAWL") {
            this.transaction_type = TransactionType.WITHDRAWL; 
        }
    
    }

    public String create_transaction_id() {
        return UUID.randomUUID().toString().replaceAll("-", "");
    }

}