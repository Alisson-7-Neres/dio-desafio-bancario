package model;

import java.math.BigDecimal;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Data
@EqualsAndHashCode
@Getter
public class Account {
    int numberAccount;
    BigDecimal balance = new BigDecimal("0.0");
    
    @Override
    public String toString() {
        return "Número da conta: " + numberAccount + "\n" +
                "Saldo: " + balance
                ;
    }
}

