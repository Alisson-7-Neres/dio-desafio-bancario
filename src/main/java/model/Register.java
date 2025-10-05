package model;

import java.math.BigDecimal;
import java.util.Objects;

import lombok.Data;

@Data
public class Register {

	private String day;
	private String time;
	private BigDecimal deposit;
	
	public Register() {}

	public Register(String log, String time ,BigDecimal deposit) {
		this.day = log;
		this.time = time;
		this.deposit = deposit;
	}
	
	@Override
	public String toString() {
		return "\n#####Transações#####\n" + "Dia: " + day + "\nHoras: " + time + "\nValor: R$" + deposit;
	}
	
	@Override
	public boolean equals(Object object) {
		if (this == object) return true;
		if (!(object instanceof Register)) return false;
		Register register = (Register) object;
		return Objects.equals(day, register.day) &&
				Objects.equals(deposit,  register.deposit);
	}
	
	@Override 
	public int hashCode() {
		return Objects.hash(day, deposit);
	}

}
