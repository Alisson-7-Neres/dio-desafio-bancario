package model;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@EqualsAndHashCode
@Getter
@Setter
public class User {

    String name;
    String password;
    Account account;
    Pix pix;
    Investment investment;
    Register register;

}
